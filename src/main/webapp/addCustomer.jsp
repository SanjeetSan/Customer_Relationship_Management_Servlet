<!DOCTYPE html>
<html>
<head>
<title>Add Customer</title>
</head>
<body>
	<form action="MainServlet" method="post">
	<h2>Add Customer Details</h2>
		Customer Name <input type = "text" name = "customername"><br><br>
		Email <input type = "email" name = "email"><br><br>
		Phone <input type = "number" name="phone"><br><br>
		Join Date <input type = "date" name="date"><br><br>
		Status <input type="text" name="status"><br><br>
		Remarks <br><br><textarea rows="3" cols="10" name="remarks"></textarea><br><br>
		<input type="submit" value="Submit">	
		<input type="hidden" name="operation" value="newRecord">
	</form>
</body>
</html>