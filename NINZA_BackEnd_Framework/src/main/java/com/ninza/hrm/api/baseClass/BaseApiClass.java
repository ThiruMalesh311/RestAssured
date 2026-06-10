package com.ninza.hrm.api.baseClass;

import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.ninza.hrm.api.genericutility.DataBaseUtility;
import com.ninza.hrm.api.genericutility.FileUtility;
import com.ninza.hrm.api.genericutility.javaUtility;

import static io.restassured.RestAssured.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseApiClass {
	
	public javaUtility jlib = new javaUtility();
	public FileUtility flib = new FileUtility();
	public DataBaseUtility dlib= new DataBaseUtility();
	
	public static RequestSpecification specReqObj;//we can use in every cls so make them as static 
	public static  ResponseSpecification specRespObj;
	
	@BeforeSuite
	public void configBS() throws Throwable {
		
		dlib.connectToDB();
		System.out.println("===================Connect To DB==================");
		
		//comman req
		RequestSpecBuilder builder= new RequestSpecBuilder();
		builder.setContentType(ContentType.JSON);
	//	builder.setAuth(basic("username", "password"));//here i am using auth2.0 so no need of this
		//builder.addHeader("", "");
		builder.setBaseUri(flib.getDataFromPropertiesFile("BASEUri"));
		
		//we should use this method compulsory (build())At last
		       specReqObj = builder.build();
		       
		//common response 
		       ResponseSpecBuilder respBuilder=new ResponseSpecBuilder();
		       respBuilder.expectContentType(ContentType.JSON);
		            specRespObj = respBuilder.build();
		
	}
	
	@AfterSuite
	public void config() throws SQLException {
		dlib.closeDB();
		System.out.println("===========Disconnect to DB===============");
	}

}
