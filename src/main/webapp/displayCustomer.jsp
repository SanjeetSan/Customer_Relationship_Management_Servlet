<%@ page import="com.wipro.crm.bean.CrmBean"%>
<!DOCTYPE html>
<html>
<head>
<title>Customer Details</title>
</head>
<body>

	<%
	CrmBean bean = (CrmBean) request.getAttribute("bean");

	if (bean == null) {
	%>
	<h3>No matching records exists! Please try again!</h3>
	<%
	} else {
	%>

	<h2>Customer Details</h2>
	Record ID :	<%=bean.getRecordId()%><br><br> 
	Customer Name : <%=bean.getCustomerName()%><br><br> 
	Email : <%=bean.getEmail()%><br><br> 
	Phone : <%=bean.getPhone()%><br><br> 
	Join Date : <%=bean.getJoinDate()%><br><br> 
	Status : <%=bean.getStatus()%><br><br> 
	Remarks : <%=bean.getRemarks()%><br><br>
	<%
}
%>

</body>
</html>