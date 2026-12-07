<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Staff Registration</title>
</head>
<body>

 <form action="register" method="post">

        <input type="text" name="staffid" placeholder="Enter ID" required><br><br>

        <input type="text" name="staffname" placeholder="Enter Name" required><br><br>

        <input type="text" name="staffrole" placeholder="Enter Role" required><br><br>

        <input type="password" name="staffpassword" placeholder="Enter Password" required><br><br>

        <input type="email" name="staffemail" placeholder="Enter Email" required><br><br>

        <button type="submit">Register</button>

    </form>

    <p>Already have an account? <a href="login.jsp">Login</a></p>

</body>
</html>