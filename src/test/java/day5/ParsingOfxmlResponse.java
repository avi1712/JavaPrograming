package day5;

import static io.restassured.RestAssured.*;
import static	io.restassured.matcher.RestAssuredMatchers.*;
import static	org.hamcrest.Matchers.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;


public class ParsingOfxmlResponse {
 
	@Test
	public  void parseXmlResponse() {
		
		
  Response res=
        given()
		.header("accept","application/xml")
		
		.when()
		.get("https://petstore.swagger.io/v2/pet/findByStatus?status=available");
		
//		.then()
//		.statusCode(200)
//		.body("pets.Pet[4].name",equalTo("dogge"))
//		.log().all();
//		
		String id=res.xmlPath().get("pets.Pet[4].id");	
		
		String name=res.xmlPath().get("pets.Pet[4].name").toString();	
		
		System.out.println(name + " name");
		
		System.out.println(id + " id");
		System.out.println("Response---"+res.toString());
		
		XmlPath xmlObj = new XmlPath(res.asString());
		
		List<String> list = xmlObj.getList("pets.Pet.name");
		
		System.out.print(list);
		boolean status=false;
		
		for(String names:list) {
			if(names.equalsIgnoreCase("fish")) {
				System.out.println();
				System.out.println(names+ " ---actualName");
				status=true;
				
				return;
			}
		}
		
		Assert.assertTrue(status, "name not found ");
	}
	
	
	
	
	
	
}
