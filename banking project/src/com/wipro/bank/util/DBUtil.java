package com.wipro.bank.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	private static Connection connection = null;
//	public static void main(String arg[])
//	{
//		DBUtil.getDBConnection();
//	}

	public static Connection getDBConnection() {
		
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			String url ="jdbc:oracle:thin:@localhost:1521:XE";
			String username ="B2025102510013"; //B2025102510013
			String password = "B2025102510013";
			
			connection = DriverManager.getConnection(url,username,password);
			
			//System.out.println("concetion okay driver okay");
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		//write code here
		return connection;
	}
}
