package com.student.controller;

import com.student.dao.StudentDAO;
import com.student.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/staff")
public class StaffServlet extends HttpServlet {
    private final StudentDAO dao = new StudentDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // check auth
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "addForm":
                    req.getRequestDispatcher("/staff/addStudent.jsp").forward(req, resp);
                    break;
                case "add":
                    // should be POST, but support GET for convenience
                    doAdd(req, resp);
                    break;
                case "editForm":
                    String idStr = req.getParameter("id");
                    if (idStr != null) {
                        int id = Integer.parseInt(idStr);
                        Student s = dao.getStudentById(id);
                        req.setAttribute("student", s);
                        req.getRequestDispatcher("/staff/editStudent.jsp").forward(req, resp);
                    } else {
                        resp.sendRedirect(req.getContextPath() + "/staff?action=list");
                    }
                    break;
                case "delete":
                    String del = req.getParameter("id");
                    if (del != null) {
                        dao.deleteStudent(Integer.parseInt(del));
                    }
                    resp.sendRedirect(req.getContextPath() + "/staff?action=list");
                    break;
                case "list":
                default:
                    List<Student> list = dao.getAllStudents();
                    req.setAttribute("students", list);
                    req.getRequestDispatcher("/staff/viewStudents.jsp").forward(req, resp);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // handle add/edit via POST (add/edit operations)
        String action = req.getParameter("action");
        if ("add".equals(action)) {
            doAdd(req, resp);
        } else if ("update".equals(action)) {
            doUpdate(req, resp);
        } else {
            doGet(req, resp);
        }
    }

    private void doAdd(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Student s = new Student();
        s.setName(req.getParameter("name"));
        s.setEmail(req.getParameter("email"));
        s.setCourse(req.getParameter("course"));
        s.setPhone(req.getParameter("phone"));
        try {
            dao.addStudent(s);
            // Optionally create a user row for this student manually (not automatic here)
            resp.sendRedirect(req.getContextPath() + "/staff?action=list");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void doUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Student s = new Student();
            s.setStudentId(Integer.parseInt(req.getParameter("studentId")));
            s.setName(req.getParameter("name"));
            s.setEmail(req.getParameter("email"));
            s.setCourse(req.getParameter("course"));
            s.setPhone(req.getParameter("phone"));
            dao.updateStudent(s);
            resp.sendRedirect(req.getContextPath() + "/staff?action=list");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
