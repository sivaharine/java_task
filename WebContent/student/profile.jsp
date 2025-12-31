<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.student.model.Student" %>
<%
    Student s = (Student) request.getAttribute("student");
%>
<html>
<head><title>My Profile</title></head>
<body>
<a href="<%=request.getContextPath()%>/logout">Logout</a> |
<a href="<%=request.getContextPath()%>/student">Refresh</a>
<h2>My Profile</h2>
<form action="<%=request.getContextPath()%>/student" method="post">
    Name: <input type="text" name="name" value="<%= s!=null?s.getName():"" %>"/><br/>
    Email: <input type="email" name="email" value="<%= s!=null?s.getEmail():"" %>"/><br/>
    Course: <input type="text" name="course" value="<%= s!=null?s.getCourse():"" %>"/><br/>
    Phone: <input type="text" name="phone" value="<%= s!=null?s.getPhone():"" %>"/><br/>
    <button type="submit">Update Profile</button>
</form>
</body>
</html>
