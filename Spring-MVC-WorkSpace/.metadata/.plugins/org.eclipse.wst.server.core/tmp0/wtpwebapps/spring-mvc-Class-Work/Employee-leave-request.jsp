<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Leave Request letter</title>
</head>
<body>
	<h1>Employee id :  ${employee.employeeid}</h1>
	<h1>Leave Start from : ${employee.startDate}</h1>
	<h1>Leave Ends in : ${employee.endDate}</h1>
	
	<button>Approve</button> <br><br>
	<button>Decline</button>
</body>
</html>