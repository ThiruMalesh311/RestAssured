package com.ninza.hrm.api.employetest;

import static io.restassured.RestAssured.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;
import com.ninza.hrm.api.pojoclass.EmployePOJO;
import com.ninza.hrm.api.pojoclass.ProjectPojo;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class EmployeTest {

			
	@Test
	public void addEmployeeTest() throws SQLException {
		
		Random random = new Random();
		int ranNum = random.nextInt(5000);	
		
		//to validate in db i am storing this
		String projectName = "RCB_Bangalore"+ranNum;
		String userName = "user_"+ranNum;
		
	//Api =>01 add a project in side Server
	     ProjectPojo pobj= new ProjectPojo(projectName, "Created", "tss", 0);
	
	                       given()
	    		                 .contentType(ContentType.JSON)
	    		                 .body(pobj)
	                       .when()
	                             .post("http://49.249.29.4:8091/addProject")
	                       .then()
   	                              .log().all(); 
	         
	          
	           //Api =>02 Add employee to Same Project 
	             //to add emp take help of swagger doc in that we have module "employee-controller"(post: /employees)
	            // we have body so create pojo cls for that 1st
	            //to generate pojo class we can use online tool "Online POJO Class Generator";
	          
	          //Create empPojo cls object
	          
	         EmployePOJO empObj=new EmployePOJO("TestEngineer", "27/11/1998", "tss@gmail.com", userName, 18, "8884554620", projectName, "ROLE_EMPLOYEE", userName);
	            //here i am using reqChaining concept for "projectName" & "role" Capture frm "Scema Validation" in SwaggerDOC(->models->employee->projectrole select any one");
	                        
	                    given()
	                        .contentType(ContentType.JSON)
	                        .body(empObj)
	                    .when()
                               .post("http://49.249.29.4:8091/employees")
	                    .then()
	                             .assertThat().contentType(ContentType.JSON)
	                             .assertThat().statusCode(201)
	                             .and()
	                             .time(Matchers.lessThan(3000L))
	                             .log().all();
	        //validate empName in DB
	                    boolean flag=false;
	                    Driver driverRef = new Driver();
	                    DriverManager.registerDriver(driverRef);
	                    
	                    Connection con = DriverManager.getConnection("jdbc:mysql://49.249.29.4:3307/ninza_hrm","root@%","root");
	                    ResultSet result = con.createStatement().executeQuery("select * from employee");
	                    
	                              while(result.next() ) {
	   	                                               if(result.getString(5).equals(userName))
	   	                                                   {
	   	                                            	          flag=true;
	   	                                            	          break;
	   	                                                   }
	                                                    }
	                                con.close();
	                     Assert.assertTrue(flag,"employee in DB is not verified(not there)");
	     }
	
	//TC 04 try to add/create a employee without email id
	
	@Test
	public void addEmployeeWithoutEmailTest() throws SQLException {
		
		Random random = new Random();
		int ranNum = random.nextInt(5000);	
		
		String projectName = "RCB_Bangalore"+ranNum;
		String userName = "user_"+ranNum;
		
	//Api =>01 add a project in side Server
	     ProjectPojo pobj= new ProjectPojo(projectName, "Created", "tss", 0);
	
	                       given()
	    		                 .contentType(ContentType.JSON)
	    		                 .body(pobj)
	                       .when()
	                             .post("http://49.249.29.4:8091/addProject")
	                       .then()
   	                              .log().all(); 
	         
	      EmployePOJO empObj=new EmployePOJO("TestEngineer", "27/11/1998", "", userName, 18, "8884554620", projectName, "ROLE_EMPLOYEE", userName);
	                        
	                    given()
	                        .contentType(ContentType.JSON)
	                        .body(empObj)
	                    .when()
                               .post("http://49.249.29.4:8091/employees")
	                    .then()
	                             .assertThat().statusCode(500)
	                //email is mandatory info if not give means we will get 500"server side error"             
	                     .log().all();
	}
	
}
	                    
