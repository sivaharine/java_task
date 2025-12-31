<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ page
import="com.student.model.Student" %> <% Student student = (Student)
request.getAttribute("student"); if (student == null) {
response.sendRedirect(request.getContextPath() + "/student"); return; } %>

<!DOCTYPE html>
<html>
  <head>
    <title>Edit Profile</title>
  </head>
  <body>
    <h2>Edit My Profile</h2>

    <form action="<%=request.getContextPath()%>/student" method="post">
      <input
        type="hidden"
        name="studentId"
        value="<%= student.getStudentId() %>"
      />

      Name:<br />
      <input
        type="text"
        name="name"
        value="<%= student.getName() %>"
        required
      /><br /><br />

      Email:<br />
      <input
        type="email"
        name="email"
        value="<%= student.getEmail() %>"
        required
      /><br /><br />

      Course:<br />
      <input
        type="text"
        name="course"
        value="<%= student.getCourse() %>"
      /><br /><br />

      Phone:<br />
      <input
        type="text"
        name="phone"
        value="<%= student.getPhone() %>"
      /><br /><br />

      <button type="submit">Update Profile</button>
    </form>

    <br />
    <a href="<%=request.getContextPath()%>/student">Back to Profile</a>
  </body>
</html>
