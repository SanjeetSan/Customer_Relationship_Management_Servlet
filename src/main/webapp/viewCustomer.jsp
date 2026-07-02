<!DOCTYPE html>
<html>
<head>
<title>View Customer</title>
</head>
<body>
	<form action="MainServlet" method="post">
		<h2>View Records</h2>
		Customer Name <input type="text" name="customername"><br><br>
		Date <input type="date" name="date"><br><br>
		<button value="Submit">Submit</button>
		<input type="hidden" name="operation" value="viewRecord">
	</form>
</body>
</html>