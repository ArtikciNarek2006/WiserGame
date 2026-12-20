package com.example.wiserwebsbcontrol;
// max category name length 23 symb vertical layout;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

public class MainActivity extends AppCompatActivity {

    public static final String read_url = ":8080/WiserWeb/scoreboard";
    public static final String write_url_start = ":8080/WiserWeb/scoreboard?category_id=", write_url_middle = "&new_score=";


    LinearLayout container;
    EditText url_et;
    Button refresh_btn, post_btn;

    RequestQueue queue;
    Context ctx;

    private CategoryControl[] ccs = new CategoryControl[0];
    private Request<?> refreshRequest;
    private String loadedHost;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        container = findViewById(R.id.container);
        url_et = findViewById(R.id.url);
        refresh_btn = findViewById(R.id.refresh);
        post_btn = findViewById(R.id.post);
        ctx = this;
        queue = Volley.newRequestQueue(this);
        post_btn.setEnabled(false);
        url_et.setText("http://192.168.1.101");

        refresh_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (refreshRequest != null) {
                    refreshRequest.cancel();
                }
                post_btn.setEnabled(false);
                ccs = new CategoryControl[0];
                container.removeAllViews();
                String host = url_et.getText().toString().trim();
                refreshRequest = CategoryControl.getFromServer(host + read_url, queue, ctx, container,
                        categories -> {
                            ccs = categories;
                            loadedHost = host;
                            post_btn.setEnabled(categories.length > 0);
                        });
            }
        });

        post_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String host = url_et.getText().toString().trim();
                if (!host.equals(loadedHost)) {
                    Toast.makeText(ctx, R.string.refresh_before_posting, Toast.LENGTH_SHORT).show();
                    return;
                }
                for (CategoryControl cc : ccs) {
                    cc.updateScoreInServer(host + write_url_start, write_url_middle, queue);
                }
            }
        });

    }

    @Override
    protected void onDestroy() {
        if (refreshRequest != null) {
            refreshRequest.cancel();
        }
        queue.stop();
        super.onDestroy();
    }
}
