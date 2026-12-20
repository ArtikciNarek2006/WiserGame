package main.java.com.wiserweb;

import main.java.com.table.Answer;
import main.java.com.table.Category;
import main.java.com.table.Question;
import main.java.com.util.JSON;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@WebServlet("/getfromdb")
public class GetFromDB extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        String table = req.getParameter("tablename");
        if (table == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing tablename");
            return;
        }

        try (Connection connection = DatabaseConnection.initializeDatabase();
             Statement statement = connection.createStatement()) {
            Object[] rows;
            switch (table) {
                case "category":
                    rows = Category.getAllFromDB(statement);
                    break;
                case "question":
                    rows = Question.getAllFromDB(statement, optionalId(req, "category_id"));
                    break;
                case "answer":
                    rows = Answer.getAllFromDB(statement, optionalId(req, "answer_id"));
                    break;
                default:
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown tablename");
                    return;
            }
            resp.getWriter().print(JSON.stringifyArray(rows));
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Expected an integer ID");
        } catch (SQLException e) {
            log("Could not read quiz data", e);
            resp.sendError(HttpServletResponse.SC_SERVICE_UNAVAILABLE, "Quiz database unavailable");
        }
    }

    private static int optionalId(HttpServletRequest req, String parameter) {
        String value = req.getParameter(parameter);
        return value == null || value.isEmpty() ? -1 : Integer.parseInt(value);
    }
}
