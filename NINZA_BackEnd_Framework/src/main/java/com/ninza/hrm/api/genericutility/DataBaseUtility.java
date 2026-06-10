package com.ninza.hrm.api.genericutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class DataBaseUtility {
	
	                static FileUtility flib=new FileUtility();
	
	               static Connection con = null;
	               static ResultSet result = null;
	          //Sir's method 
	                  public static void connectToDB() throws Throwable {
		                             Driver driverRef;
		                             try { 
		                            	    driverRef = new Driver();
		                            	    DriverManager.registerDriver(driverRef);
		                            	    con = DriverManager.getConnection(flib.getDataFromPropertiesFile("DBUrl"), flib.getDataFromPropertiesFile("DB_Username"), flib.getDataFromPropertiesFile("DB_Password"));
		                             } 
		                             catch(SQLException e) {
		                            	 
		                            	 e.printStackTrace();
		                             }
	 }
	                  
	         //getDataFrom DB method to retrive data from database as key value pair
	                  
	                  public ResultSet executeQuery(String query) throws Throwable {
	                	  
	              		try {
	              			    result = con.createStatement().executeQuery(query);
	              			    return result;
	              		} 
	              		catch (Exception e) {
	              			                    e.printStackTrace();
	              		}
	              		finally {
	              			
	              		}

	              		return result;
	              	}
	                  
	              //close database conn
	                  public static void closeDB() throws SQLException {
	                	  con.close();
	                	  
	                  }
	                  
	     //Method to verify data in db
	                  
	         public static boolean executeQueryVerifyAndGetData(String query, int columnIndex, String expectedData) throws Throwable {
	        	 
	        	 boolean flag=false;
	        	        result= con.createStatement().executeQuery(query);
	        	        
	        	   while(result.next()) {
	        		             if(result.getString(columnIndex).equals(expectedData)) {
	        		            	 flag =true;
	        		            	 break;
	        		             }
	        	   }
	        	   if(flag) {
	        		           System.out.println(expectedData + "===> data verified in DataBase table ");
	        		           return true;
	        	   }else {
	        	             System.out.println(expectedData +"===> data not verified in data base table");
				            return false;
	        	   }
	         }
	                  
	
//============================================================================================================================================
	// Method -1

	public void getDBconnection(String url, String username, String password) throws SQLException {
		// 1st get driver from Mysql(driver object)
		try {
			Driver driver = new Driver(); // get driver from com.mysqi.jdbc.driver package
			DriverManager.registerDriver(driver); // registeration of driver ..or load DB
			con = DriverManager.getConnection(url, username, password); // conection obj should come from
																		// "java.sql.SQLException" this package
		} catch (Exception e) {
		}
	}

	// [OR]
	// in all test case /test script if we are useing only one data base insted of
	// passing( url,un,pswd)all time just hard code it here
	// getDBconnection() :-OverLoaded method we can use anyone among this two
	public void getDBconnection() {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);

			con = DriverManager.getConnection("jdbc:mysql:/localhost:3306/projects", "root", "root");
		} catch (Exception e) {
		}
	}

	// Method:-2 close connection
	public void closeDBconnection() throws SQLException {
		try {
			con.close(); // no arguments required because connection object is declared in global area so
							// i can access this to close
		} catch (Exception e) {
		}
	}

	// methods for execution of Select query and non-select query (this is used by
	// test script developer while excecuting querys in scripts)

	// Method-3(Select Query) //always keep program inside try catch block if u are
	// writing on DB(if it not execute try&catch handle exception)
	public ResultSet executeSelectQuery(String query) throws Throwable {
		//ResultSet result = null;given in global 
		try {
			Statement stat = con.createStatement();
			result = stat.executeQuery(query);
		} catch (Exception e) {
		}

		return result;// keep it in global area;
	}

	// Method 4 (execute non select query)
	public int executeNonSelectQuery(String query) {
		int result = 0;
		try {
			Statement stat = con.createStatement();
			result = stat.executeUpdate(query);
		} catch (Exception e) {
			
		}

		return result;

	}

}
