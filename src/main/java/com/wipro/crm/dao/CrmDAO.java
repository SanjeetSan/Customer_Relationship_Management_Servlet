package com.wipro.crm.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.crm.bean.CrmBean;
import com.wipro.crm.util.DBUtil;

public class CrmDAO {
	Connection con = null;

	public String createRecord(CrmBean bean) {
		try {
			con = DBUtil.getDBConnection();
			String ins_Query = "INSERT INTO CRM_TB VALUES (?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(ins_Query);
			ps.setString(1, bean.getRecordId());
			ps.setString(2, bean.getCustomerName());
			ps.setString(3, bean.getEmail());
			ps.setString(4, bean.getPhone());
			ps.setDate(5, new java.sql.Date(bean.getJoinDate().getTime()));
			ps.setString(6, bean.getStatus());
			ps.setString(7, bean.getRemarks());
			int rows = ps.executeUpdate();
			return (rows > 0 ? "Success" : "Fail");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "Fail";
	}

	public CrmBean fetchRecord(String customerName, Date joinDate) {
		try {
			con = DBUtil.getDBConnection();
			String fetch_Query = "SELECT * FROM CRM_TB WHERE CUSTOMERNAME = ? AND JOIN_DATE = ? ";
			PreparedStatement ps = con.prepareStatement(fetch_Query);
			ps.setString(1, customerName);
			ps.setDate(2, joinDate);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				CrmBean bean = new CrmBean();
				bean.setRecordId(rs.getString(1));
				bean.setCustomerName(rs.getString(2));
				bean.setEmail(rs.getString(3));
				bean.setPhone(rs.getString(4));
				bean.setJoinDate(rs.getDate(5));
				bean.setStatus(rs.getString(6));
				bean.setRemarks(rs.getString(7));
				return bean;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public String generateRecordID(String customerName, Date joinDate) {
		String id = "";
		try {
			con = DBUtil.getDBConnection();
			String quer = "SELECT CRM_SEQ.NEXTVAL FROM DUAL";
			PreparedStatement ps = con.prepareStatement(quer);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				String cusname = customerName.substring(0, 2).toUpperCase();
				DateFormat format = new SimpleDateFormat("yyyyMMdd");
				String temp = format.format(joinDate);
				int seq = rs.getInt(1);
				id = temp + cusname + seq;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return id;
	}

	public boolean recordExists(String customerName, Date joinDate) {
		try {
			con = DBUtil.getDBConnection();
			String exist = "SELECT * FROM CRM_TB WHERE CUSTOMERNAME = ? AND JOIN_DATE = ?";
			PreparedStatement ps = con.prepareStatement(exist);
			ps.setString(1, customerName);
			ps.setDate(2, joinDate);
			ResultSet rs = ps.executeQuery();
			while (rs.next())
				return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public List<CrmBean> fetchAllRecords() {
		List<CrmBean> list = new ArrayList<CrmBean>();
		try {
			con = DBUtil.getDBConnection();
			String query = "SELECT * FROM CRM_TB";
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				CrmBean bean1 = new CrmBean();
				bean1.setRecordId(rs.getString(1));
				bean1.setCustomerName(rs.getString(2));
				bean1.setEmail(rs.getString(3));
				bean1.setPhone(rs.getString(4));
				bean1.setJoinDate(rs.getDate(5));
				bean1.setStatus(rs.getString(6));
				bean1.setRemarks(rs.getString(7));
				list.add(bean1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

}
