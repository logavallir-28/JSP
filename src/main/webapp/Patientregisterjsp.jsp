<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Patient Registration</title>
</head>
<body>
<form action="insertpatient" method="post">

    <input type="text" name="patientname" placeholder="Enter Patient Name" required><br><br>

    <input type="number" name="age" placeholder="Enter Age" required><br><br>

    <input type="text" name="phoneno" placeholder="Enter Phone Number" required><br><br>

    <input type="text" name="problem" placeholder="Enter Problem" required><br><br>

    <input type="text" name="doctorname" placeholder="Enter Doctor Name" required><br><br>

    <input type="text" name="timing" placeholder="Enter Timing" required><br><br>

    <button type="submit">Register</button>

</form>

</body>
</html>