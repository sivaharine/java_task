<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ page
import="java.util.List, com.student.model.Student" %> <% List<Student>
  students = (List<Student
    >) request.getAttribute("students"); %>
    <html>
      <head>
        <title>Students</title>
      </head>
      <body>
        <a href="<%=request.getContextPath()%>/logout">Logout</a> |
        <a href="<%=request.getContextPath()%>/staff?action=addForm"
          >Add Student</a
        >
        <h2>Student List</h2>
        <table border="1" cellpadding="6">
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Course</th>
            <th>Phone</th>
            <th>Actions</th>
          </tr>
          <% if (students != null) { for (Student s : students) { %>
          <tr>
            <td><%= s.getStudentId() %></td>
            <td><%= s.getName() %></td>
            <td><%= s.getEmail() %></td>
            <td><%= s.getCourse() %></td>
            <td><%= s.getPhone() %></td>
            <td>
              <a
                href="<%=request.getContextPath()%>/staff?action=editForm&id=<%=s.getStudentId()%>"
                >Edit</a
              >
              |
              <a
                href="<%=request.getContextPath()%>/staff?action=delete&id=<%=s.getStudentId()%>"
                onclick="return confirm('Delete?')"
                >Delete</a
              >
            </td>
          </tr>
          <% } } %>
        </table>
      </body>
    </html>
  </Student></Student
>
