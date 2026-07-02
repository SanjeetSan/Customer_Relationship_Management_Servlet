package com.wipro.crm.service;

import java.sql.Date;
import java.util.List;

import com.wipro.crm.bean.CrmBean;
import com.wipro.crm.dao.CrmDAO;
import com.wipro.crm.util.InvalidInputException;

public class Administrator {
	public String addRecord(CrmBean bean) throws InvalidInputException {
		if (bean == null || bean.getCustomerName() == null || bean.getJoinDate() == null)
			throw new InvalidInputException();

		else if (bean.getCustomerName().length() < 2)
			return "INVALID CUSTOMER NAME";

		else if (!bean.getEmail().contains("@"))
			return "INVALID EMAIL";

		else if (bean.getPhone().length() != 10 || bean.getPhone().length() < 10)
			return "INVALID PHONE";

		CrmDAO dao = new CrmDAO();
		if (dao.recordExists(bean.getCustomerName(), new java.sql.Date(bean.getJoinDate().getTime()))) {
			return "ALREADY EXISTS";
		}
		String recordId = dao.generateRecordID(bean.getCustomerName(), new java.sql.Date(bean.getJoinDate().getTime()));
		bean.setRecordId(recordId);
		return dao.createRecord(bean);
	}

	public CrmBean viewRecord(String customerName, Date joinDate) {
		CrmDAO dao = new CrmDAO();
		return dao.fetchRecord(customerName, joinDate);
	}

	public List<CrmBean> viewAllRecords() {
		CrmDAO dao = new CrmDAO();
		return dao.fetchAllRecords();
	}
}
