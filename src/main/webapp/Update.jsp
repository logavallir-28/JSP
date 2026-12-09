<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Patient Update Form</title>
</head>
<body>
<form action="updatepatient" method="post">

<input type="number" name="token" placeholder="Enter Token" required><br><br>

    <input type="text" name="patientname" placeholder="Enter Patient Name" required><br><br>

    <input type="number" name="age" placeholder="Enter Age" required><br><br>

    <input type="text" name="phoneno" placeholder="Enter Phone Number" required><br><br>

    <input type="text" name="problem" placeholder="Enter Problem" required><br><br>

    <input type="text" name="doctorname" placeholder="Enter Doctor Name" required><br><br>

    <input type="text" name="timing" placeholder="Enter Timing" required><br><br>

    <button type="submit">Update</button>

</form>

</body>
</html>