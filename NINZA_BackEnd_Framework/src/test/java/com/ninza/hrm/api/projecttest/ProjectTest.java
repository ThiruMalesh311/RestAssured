package com.ninza.hrm.api.projecttest;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;
import com.ninza.hrm.api.baseClass.BaseApiClass;
import com.ninza.hrm.api.genericutility.DataBaseUtility;
import com.ninza.hrm.api.genericutility.FileUtility;
import com.ninza.hrm.api.genericutility.javaUtility;
import com.ninza.hrm.api.pojoclass.ProjectPojo;
import com.ninza.hrm.constants.endpoints.IEndPoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Random;

public class ProjectTest extends BaseApiClass{
	//manual test case 01 & 02
	
	//we should use this members in @test2(duplicate tc )so i am making them global
	ProjectPojo pobj;
	
	//if u wanto validate projectName using assertion in tc2 you should make projectname also global other wise No need;
	
	@Test
	public void addSingleProjectWithCreatedTest() throws Throwable {
		
		     //we should not hardcode url in testscript so reading frm propertyFile
		String BASEURI = flib.getDataFromPropertiesFile("BASEUri");
		
		               //tp verify  MSG from Response
		              //("Successfull Msg" & to verify same project created in DataBase or Not i am storing this data in string");
		String expectedSucMsg = "Successfully Added";
		String projectName = "RCB_Bangalore28_"+jlib.getRandomNumber();
		
		
	              //Create an object to pojo class
	   pobj= new ProjectPojo( projectName, "Created", "Tss", 0);
	
	//verify the projectName in API layer
	Response resp = given()
			
			                    .spec(specReqObj)//after given it should be 1st stmt
	                             .body(pobj)
	               .when()
	                            .post(IEndPoints.ADDProj);
	
	              resp.then()
	                              .assertThat().statusCode(201)
	                              .assertThat().time(Matchers.lessThan(3000L))
	                             
	                              .spec(specRespObj)//it should be last stmt
	                             // .assertThat().contentType(ContentType.JSON)
	                              
	                              .log().all();
	
	            String actMsg = resp.jsonPath().get("msg");//after fecting we cant use restassured assertion for validation so here 
	                                           //i am using testng assertion for validation
	                   Assert.assertEquals(expectedSucMsg, actMsg);
	
	//verify the same ProjectName in DB layer (same project present in DB layer or not)
	//verify the same ProjectName in DB layer (same project present in DB layer or not)
	
	         boolean flag = dlib.executeQueryVerifyAndGetData("select * from project", 4, projectName);
	        Assert.assertTrue(flag,"Project in DB is not verified");
  }
	
	//Manual tc 02 (create duplicate project)
	//if i run alone this tc i will get null pointer exp so i am using dependson() so tc1 automatically run when we execute tc 02 so null pointer exception can be avoided
	
	@Test(dependsOnMethods = "addSingleProjectWithCreatedTest")
	public void createDuplicateProjectTest() throws Throwable {
		
		String BASEURI = flib.getDataFromPropertiesFile("BASEUri");
		
		       given()
		            .spec(specReqObj)
		            //.contentType(ContentType.JSON)
		            .body(pobj)
		       .when()
		             .post(IEndPoints.ADDProj)
		        .then()
		             .spec(specRespObj)
		             
		              .assertThat().statusCode(409)
		              .log().all();
	}
	//you can copy program of 1st tc create project or just make pobj as globle and write program  like this ;
	
}

