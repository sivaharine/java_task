package com.student.controller;

import com.student.dao.StudentDAO;
import com.student.model.Student;
import com.student.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        User user = (User) session.getAttribute("user");

        if ("STAFF".equalsIgnoreCase(user.getRole())) {
            // staff viewing a specific student? redirect to staff list
            resp.sendRedirect(req.getContextPath() + "/staff?action=list");
            return;
        }

        Integer studentId = user.getStudentId();
        if (studentId == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "No student profile linked.");
            return;
        }

        Student s = dao.getStudentById(studentId);
        req.setAttribute("student", s);
        req.getRequestDispatcher("/student/profile.jsp").forward(req, resp);
    }

    // Update profile (student edits own profile)
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        User user = (User) session.getAttribute("user");
        Integer studentId = user.getStudentId();
        if (studentId == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "No student profile linked.");
            return;
        }

        Student s = new Student();
        s.setStudentId(studentId);
        s.setName(req.getParameter("name"));
        s.setEmail(req.getParameter("email"));
        s.setCourse(req.getParameter("course"));
        s.setPhone(req.getParameter("phone"));

        try {
            dao.updateStudent(s);
            resp.sendRedirect(req.getContextPath() + "/student");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
