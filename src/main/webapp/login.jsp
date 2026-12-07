<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Staff Login</title>
</head>
<body>
 <form action="login" method="post">

        <input type="text" name="staffid" placeholder="Enter ID" required><br><br>

        <input type="password" name="staffpassword" placeholder="Enter Password" required><br><br>

        <button type="submit">Login</button>

    </form>

    <p>Don't have an account? <a href="register.jsp">Register</a></p>

</body>
</html>