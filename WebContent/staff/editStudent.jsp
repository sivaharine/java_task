<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ page
import="com.student.model.Student" %> <% Student s = (Student)
request.getAttribute("student"); %>
<html>
  <head>
    <title>Edit Student</title>
  </head>
  <body>
    <a href="<%=request.getContextPath()%>/staff?action=list">Back to list</a>
    <h2>Edit Student</h2>
    <form action="<%=request.getContextPath()%>/staff" method="post">
      <input type="hidden" name="action" value="update" />
      <input type="hidden" name="studentId" value="<%= s!=null?
      s.getStudentId(): "" %>"/> Name: <input type="text" name="name" value="<%=
      s!=null?s.getName():"" %>" required/><br />
      Email: <input type="email" name="email" value="<%= s!=null?s.getEmail():""
      %>" required/><br />
      Course: <input type="text" name="course" value="<%=
      s!=null?s.getCourse():"" %>"/><br />
      Phone: <input type="text" name="phone" value="<%= s!=null?s.getPhone():""
      %>"/><br />
      <button type="submit">Update</button>
    </form>
  </body>
</html>
