package main.java.com.wiserweb;

import main.java.com.table.CategoryRated;
import main.java.com.util.JSON;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@WebServlet("/scoreboard")
public class Scoreboard extends HttpServlet {
    private CategoryRated[] categories;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        try (Connection connection = DatabaseConnection.initializeDatabase();
             Statement statement = connection.createStatement()) {
            categories = CategoryRated.getAllFromDB(statement);
        } catch (SQLException e) {
            throw new ServletException("Could not load scoreboard categories", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.setHeader("Cache-Control", "no-store");
        PrintWriter writer = resp.getWriter();

        String categoryId = req.getParameter("category_id");
        if (categoryId == null || categoryId.isEmpty()) {
            writer.print(JSON.stringifyArray(categories));
            return;
        }

        try {
            int id = Integer.parseInt(categoryId);
            int score = Integer.parseInt(req.getParameter("new_score"));
            for (CategoryRated category : categories) {
                if (category.id == id) {
                    category.setScore(score);
                    writer.print("[\"success\"]");
                    return;
                }
            }
            writer.print("[\"error\", \"Unknown category\"]");
        } catch (NumberFormatException e) {
            writer.print("[\"error\", \"Expected an integer category_id and new_score\"]");
        }
    }
}
