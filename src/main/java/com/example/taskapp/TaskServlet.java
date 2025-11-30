package com.example.taskapp;

import com.google.gson.Gson;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class TaskServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json; charset=UTF-8");

        List<Map<String, Object>> tasks = List.of(
                Map.of("id", 1, "title", "Backend Setup", "status", "In Progress"),
                Map.of("id", 2, "title", "UI Wireframes", "status", "Completed")
        );

        resp.getWriter().write(new Gson().toJson(tasks));
    }
}
