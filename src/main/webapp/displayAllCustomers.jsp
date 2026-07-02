<%@ page import="java.util.List"%>
<%@ page import="com.wipro.crm.bean.CrmBean"%>

<!DOCTYPE html>
<html>
<head>
<title>All Customers</title>
</head>
<body>
	<%
	List<CrmBean> list = (List<CrmBean>) request.getAttribute("list");
	if (list == null || list.isEmpty()) {
	%>
	<h3>No records available!</h3>
	<%
	} else {
	%>
	<h2>All Customer Records</h2>
	<table border="1">
		<tr>
			<th>Record ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Phone</th>
			<th>Join Date</th>
			<th>Status</th>
			<th>Remarks</th>
		</tr>
		<%
		for (CrmBean bean : list) {
		%>
		<tr>
			<td><%=bean.getRecordId()%></td>
			<td><%=bean.getCustomerName()%></td>
			<td><%=bean.getEmail()%></td>
			<td><%=bean.getPhone()%></td>
			<td><%=bean.getJoinDate()%></td>
			<td><%=bean.getStatus()%></td>
			<td><%=bean.getRemarks()%></td>
		</tr>
		<%
		}
		%>
	</table>
	<%
	}
	%>
</body>
</html>