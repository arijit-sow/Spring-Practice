<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Form</title>
</head>
<body>
<h1>Employee login Form</h1>
    <form action="submit" method="post">
              
            <label>Employee id</label><br>
            <input type="text" name="employeeId"><br>
            
            <label>Start Date</label><br>
            <input type="date" name="startDate"><br>
            
            <label>End date</label><br>
            <input type="date" name="endDate"><br><br>
            
            <button type="submit">Submit</button>
    </form>   
</body>
</html>