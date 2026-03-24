package com.wipro.bank.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Date;

import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.dao.BankDAO;
import com.wipro.bank.util.InsufficientFundsException;

public class BankMain {
	public static void main(String[] args) throws InsufficientFundsException {
		
		BankMain bank = new BankMain();
		TransferBean bean = new TransferBean();
		
		//System.out.println(bank.transfer(null));
		
		//System.out.println(bank.checkBalance("1234567890"));
		//bean.setFromAccountNumber("");
		
		bean.setFromAccountNumber("1231231231");
		
		bean.setAmount(500);
		bean.setToAccountNumber("1234567891");
		Date d = new Date();
		bean.setDateOfTransaction(d);
		
		
		System.out.println(bank.transfer(bean));
		
		//write code here
	}

	public String checkBalance(String accountNumber) throws InsufficientFundsException {
		
		//write code here
		BankDAO dao = new BankDAO();
		
		if(!dao.validateAccount(accountNumber))
			return "ACCOUNT NUMBER INVALID";		
		
		
		float balance=dao.findBalance(accountNumber);
		return "BALANCE IS:"+balance;
	}

	public String transfer(TransferBean transferBean) {
		String status = "";
		
		try
		{
		if(transferBean==null)
			return "INVALID";
		 BankDAO dao = new BankDAO();
		 
		
		 
		if(!dao.validateAccount(transferBean.getToAccountNumber()))
			return "INVALID ACCOUNT";
		if(!dao.validateAccount(transferBean.getFromAccountNumber()))
			return "INVALID ACCOUNT";
		
        
		if(!dao.validateAccount(transferBean.getFromAccountNumber()))
			throw new InsufficientFundsException();
		
		if(!dao.validateAccount(transferBean.getToAccountNumber()))
			throw new InsufficientFundsException();
		
        float Frombalance=dao.findBalance(transferBean.getFromAccountNumber());
 		
		float Tobalance=dao.findBalance(transferBean.getToAccountNumber());
		
		//System.out.println("from"+Frombalance);
		//System.out.println("to"+Tobalance);
		
		
		
		float amt = transferBean.getAmount();
		
		//System.out.println("amount:"+amt);
		
		if(Frombalance < amt)
			throw new InsufficientFundsException();
		
		
		boolean sat1=dao.updateBalance(transferBean.getFromAccountNumber(), Frombalance -  transferBean.getAmount());
		
		boolean sat2=dao.updateBalance(transferBean.getToAccountNumber(),Tobalance+ transferBean.getAmount());
		
		//System.out.println(sat1);
		//System.out.println(sat2);
		
		dao.transferMoney(transferBean);
		
		
		
		if(sat1==true && sat2==true)
			return "SUCCESS";
		}
		catch(InsufficientFundsException e)
		{
			return e.toString();
		}
		
	    //write code here
		return status;
	}
}
