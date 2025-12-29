package com.comcast.crm.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class DatabaseUtility {
	Connection con;
	public void getDatabaseConnection(String url, String username, String password)
	{
		try {
			Driver dri=new Driver();
			DriverManager.registerDriver(dri);
			con= DriverManager.getConnection(url,username,password);
			
			
		} catch (SQLException e) {
			
		}
		
	}
	public void closeDbConnection()
	{
		try {
			con.close();
		} catch (SQLException e) {
			
		}
	}
	public ResultSet executeConSelectQuery(String query)
	{
		ResultSet result=null;
		try {
			Statement stat=con.createStatement();
			result=stat.executeQuery(query);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
		
	}
	public void getDbConnection()

	{
		try {
			Driver driv=new Driver();
			DriverManager.registerDriver(driv);
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","lavanya");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
