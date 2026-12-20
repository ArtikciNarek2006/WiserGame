package main.java.com.table;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Category {
    public int id;
    public String name;

    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public static Category[] getAllFromDB(Statement statement) throws SQLException {
        List<Category> categories = new ArrayList<>();
        try (ResultSet rows = statement.executeQuery("SELECT id, name FROM category ORDER BY id")) {
            while (rows.next()) {
                categories.add(new Category(rows.getInt("id"), rows.getString("name")));
            }
        }
        return categories.toArray(Category[]::new);
    }
}
