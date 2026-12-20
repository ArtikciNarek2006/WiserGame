package main.java.com.table;

import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;

public class CategoryRated extends Category {
    public volatile int score;

    public CategoryRated(int id, String name) {
        super(id, name);
    }

    public void setScore(int score) {
        this.score = score;
    }

    public static CategoryRated[] getAllFromDB(Statement statement) throws SQLException {
        return Arrays.stream(Category.getAllFromDB(statement))
                .map(category -> new CategoryRated(category.id, category.name))
                .toArray(CategoryRated[]::new);
    }
}
