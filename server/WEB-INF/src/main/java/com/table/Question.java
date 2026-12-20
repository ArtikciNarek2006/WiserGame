package main.java.com.table;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Question {
    public int id, category_id, media_volume;
    public Integer answer_id;
    public String text, media_type, media_file;

    public Question(int id, String text, String media_type, String media_file, int media_volume, int category_id, Integer answer_id) {
        this.id = id;
        this.text = text;
        this.media_type = media_type;
        this.media_file = media_file;
        this.media_volume = media_volume;
        this.category_id = category_id;
        this.answer_id = answer_id;
    }

    public static Question[] getAllFromDB(Statement statement, int categoryId) throws SQLException {
        String filter = categoryId < 0 ? "" : " WHERE category_id = " + categoryId;
        List<Question> questions = new ArrayList<>();
        try (ResultSet rows = statement.executeQuery("SELECT * FROM question" + filter + " ORDER BY id")) {
            while (rows.next()) {
                int answerId = rows.getInt("answer_id");
                boolean hasAnswer = !rows.wasNull();
                questions.add(new Question(
                        rows.getInt("id"), rows.getString("text"), rows.getString("media_type"),
                        rows.getString("media_file"), rows.getInt("media_volume"), rows.getInt("category_id"),
                        hasAnswer ? answerId : null));
            }
        }
        return questions.toArray(Question[]::new);
    }
}
