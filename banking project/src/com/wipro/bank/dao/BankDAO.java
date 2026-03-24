package com.wipro.bank.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.util.DBUtil;

public class BankDAO {
	public static void main(String arg[])
	{
		BankDAO dao = new BankDAO();
	//System.out.println(	dao.generateSequenceNumber());
		//System.out.println(dao.validateAccount("1234567898"));
		//System.out.println(dao.findBalance("1234567890"));
		//System.out.println(dao.updateBalance("1234567893", 300000.0f));
	}
	Connection con = null;
	public BankDAO()
	{
		con = DBUtil.getDBConnection();
	}

	public boolean validateAccount(String accountNumber) {
		boolean validAccountStatus = false;
		
		String selectQuery = "select * from ACCOUNT_TBL where ACCOUNT_NUMBER = ?";
		
		PreparedStatement ps;
		try {
			ps = con.prepareStatement(selectQuery);
			ps.setString(1, accountNumber);
			
			ResultSet rs = ps.executeQuery();
			if(rs.next())
				validAccountStatus = true;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			return false;
		}
		
		
		//write code here
		return validAccountStatus;
	}

	public float findBalance(String accountNumber) {
		float balance = 0f;
		
		
		if(!validateAccount(accountNumber))
			return -1;
		
		String selectQuery = "select BALANCE from ACCOUNT_TBL where ACCOUNT_NUMBER = ?";
		
		PreparedStatement ps;
		try {
			ps = con.prepareStatement(selectQuery);
			ps.setString(1, accountNumber);
			
			ResultSet rs = ps.executeQuery();
			if(rs.next())
				balance = rs.getFloat("BALANCE");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			return -1;
		}
	   //write code here
		return balance;
	}

	public boolean updateBalance(String accountNumber, float newBalance) {
		boolean status = false;
		
		
		String updateQuery = "update account_tbl set BALANCE = ? where ACCOUNT_NUMBER = ?";
		
		
		try {
			PreparedStatement ps = con.prepareStatement(updateQuery);
			ps.setFloat(1, newBalance);
			ps.setString(2,accountNumber);
			
			
			int noOfRows = ps.executeUpdate();
			//System.out.println(noOfRows);
			
			if(noOfRows>=1)
				return true;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		//write code here
		return status;
	}

	public boolean transferMoney(TransferBean transferBean) {
		boolean transferStatus = false;
		
		transferBean.setTransactionID(generateSequenceNumber());
		
		transferBean.getAmount();
		
		String insertQuery ="insert into transfer_tbl values(?,?,?,?,?)";
		
		try {
			PreparedStatement ps = con.prepareStatement(insertQuery);
			java.util.Date utilDate = transferBean.getDateOfTransaction();
			java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
			
			ps.setInt(1,transferBean.getTransactionID());
			ps.setString(2, transferBean.getFromAccountNumber());
			ps.setString(3, transferBean.getToAccountNumber());
			
			ps.setDate( 4, new java.sql.Date(transferBean.getDateOfTransaction().getTime()));
			
			//ps.setDate();
			ps.setFloat(5, transferBean.getAmount());
			
			int noOfRows = ps.executeUpdate();
			if(noOfRows>=1)
				transferStatus = true;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		//write code here
		return transferStatus;
	}

	public int generateSequenceNumber() {
		
		int id = -1;
		String seqQuery ="select transactionId_seq.nextval from dual";
		
		try {
			PreparedStatement ps = con.prepareStatement(seqQuery);
			
			ResultSet rs = 	ps.executeQuery();
			
			while(rs.next())
			{
				id = rs.getInt(1);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		 
		
		//write code here
		return id ;
	}

}
