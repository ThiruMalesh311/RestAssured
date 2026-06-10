package com.ninza.hrm.api.genericutility;

import java.io.FileReader;
import java.util.List;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.jayway.jsonpath.JsonPath;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

/**
 * 
 * @author thiru
 * 
 */
public class JsonUtility {

	FileUtility flib = new FileUtility();

	/**
	 * get the Jsondata from based on json complex xpath
	 * 
	 * @return resp
	 * @param jsonXpath
	 * @return
	 */
	public String getDataOnJsonPath(Response resp, String jsonXpath) {
		List<Object> list = JsonPath.read(resp.asString(), jsonXpath);
		return list.get(0).toString();
	}

	/**
	 * get the xmlData from based on xml complex xpath
	 * 
	 * @param resp
	 * @param xmlXpath
	 * @return
	 */
	public String getDataOnXpathPath(Response resp, String xmlXpath) {
		return resp.xmlPath().get(xmlXpath);
	}

	/**
	 * verify the data in json body based on jsonPath
	 * 
	 * @param resp
	 * @param jsonXpath
	 * @param expectedData
	 * @return
	 */
	public boolean verifyDataOnJsonPath(Response resp, String jsonXpath, String expectedData) {
		List<String> list = JsonPath.read(resp.asString(), jsonXpath);
		boolean flag = false;

		for (String str : list) {
			if (str.equals(expectedData)) {

				System.out.println(expectedData + "is available == PASS");
				flag = true;
			}
		}
		if (flag == false) {
			System.out.println(expectedData + "is not available == Fail");
		}
		return flag;
	}

	// token generation and capture token and store in local variable
	public String getAccessToken() throws Throwable {

		Response resp = given()
				             .formParam("client_id", flib.getDataFromPropertiesFile("ClientID"))
				             .formParam("client_secret", flib.getDataFromPropertiesFile("ClientSecret"))
				             .formParam("grant_type", "client_credentials")
		            .when()
				            .post("http://49.249.29.4:8180/auth/realms/ninza/protocol/openid-connect/token");
		       resp.then().log().all();
	
		       // capture data from the response
		String token = resp.jsonPath().get("access_token");
		return token;
	}

	// method

	public String getDatafromPOMJsonfile(String key) throws ParseException, Throwable {

		FileReader fileR = new FileReader("./configAppData/appcommonData.json");

		JSONParser parser = new JSONParser();
		Object obj = parser.parse(fileR);
		JSONObject map = (JSONObject) obj;
		String data = (String) map.get(key);
		return data;

	}

}
