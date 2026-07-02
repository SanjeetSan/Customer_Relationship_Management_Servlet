package com.wipro.crm.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.wipro.crm.bean.CrmBean;
import com.wipro.crm.service.Administrator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	public String addRecord(HttpServletRequest request) throws Exception {
		CrmBean bean = new CrmBean();
		bean.setRecordId(request.getParameter("recordid"));
		bean.setCustomerName(request.getParameter("customername"));
		bean.setEmail(request.getParameter("email"));
		bean.setPhone(request.getParameter("phone"));
		java.util.Date UtilDate = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("date"));
		bean.setJoinDate(UtilDate);
		bean.setStatus(request.getParameter("status"));
		bean.setRemarks(request.getParameter("remarks"));

		Administrator ad = new Administrator();
		return ad.addRecord(bean);
	}

	public CrmBean viewRecord(HttpServletRequest request) throws Exception {
		Administrator ad = new Administrator();
		String name = request.getParameter("customername");
		java.util.Date date = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("date"));
		return ad.viewRecord(name, new java.sql.Date(date.getTime()));
	}

	public List<CrmBean> viewAllRecords(HttpServletRequest request) {
		Administrator ad = new Administrator();
		return ad.viewAllRecords();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String op = request.getParameter("operation");
		if (op.equals("newRecord")) {
			String res = "";
			try {
				res = addRecord(request);
			} catch (Exception e) {
				e.printStackTrace();
			}
			if (res.equalsIgnoreCase("Fail"))
				response.sendRedirect("error.html");
			else if (res.equalsIgnoreCase("Success"))
				response.sendRedirect("success.html");
		} 
		else if (op.equals("viewRecord")) {
			CrmBean bean = new CrmBean();
			try {
				bean = viewRecord(request);
			} 
			catch (Exception e) {
				e.printStackTrace();
			}
			if (bean == null)
				response.getWriter().println("No matching records exists! Please try again!");
			else {
				request.setAttribute("bean", bean);
				request.getRequestDispatcher("displayCustomer.jsp").forward(request, response);
			}
		} 
		else if (op.equals("viewAllRecords")) {
			List<CrmBean> list = new ArrayList<CrmBean>();
			list = viewAllRecords(request);
			if (list == null)
				response.getWriter().println("No records available!	");
			else {
				request.setAttribute("list", list);
				request.getRequestDispatcher("displayAllCustomers.jsp").forward(request, response);
			}
		}
	}

}
