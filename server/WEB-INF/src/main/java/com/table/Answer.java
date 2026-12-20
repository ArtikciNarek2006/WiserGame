package main.java.com.table;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Answer {
    public int id, audio_volume;
    public String text, media_type, media_file;

    public Answer(int id, String text, String media_type, String media_file, int audio_volume) {
        this.id = id;
        this.text = text;
        this.media_type = media_type;
        this.media_file = media_file;
        this.audio_volume = audio_volume;
    }

    public static Answer[] getAllFromDB(Statement statement, int answerId) throws SQLException {
        String filter = answerId < 0 ? "" : " WHERE id = " + answerId;
        List<Answer> answers = new ArrayList<>();
        try (ResultSet rows = statement.executeQuery("SELECT * FROM answer" + filter + " ORDER BY id")) {
            while (rows.next()) {
                answers.add(new Answer(
                        rows.getInt("id"), rows.getString("text"), rows.getString("media_type"),
                        rows.getString("media_file"), rows.getInt("audio_volume")));
            }
        }
        return answers.toArray(Answer[]::new);
    }
}
