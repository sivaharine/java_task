<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Add Student</title>
  </head>
  <body>
    <a href="<%=request.getContextPath()%>/staff?action=list">Back to list</a>
    <h2>Add Student</h2>
    <form action="<%=request.getContextPath()%>/staff" method="post">
      <input type="hidden" name="action" value="add" />
      Name: <input type="text" name="name" required /><br />
      Email: <input type="email" name="email" required /><br />
      Course: <input type="text" name="course" /><br />
      Phone: <input type="text" name="phone" /><br />
      <button type="submit">Add Student</button>
    </form>
  </body>
</html>
