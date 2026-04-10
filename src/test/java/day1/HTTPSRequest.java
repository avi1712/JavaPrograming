package day1;

import static io.restassured.RestAssured.*;
import static	io.restassured.matcher.RestAssuredMatchers.*;
import static	org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.specification.RequestSpecification;
public class HTTPSRequest {
	/*
	  given() -----pre requisite like path parameter , query parameter , authentication , header
	  
	  when()    get , post , put , delete request
	  
	  then()    validate status code , extract body , cookies , response , header
	  
	 */
 int id;
	
	@Test
     public void getUserslist() {
		
		given()
		
		.when()
		.get("https://reqres.in/api/users?page=2")
		
		.then()
		.statusCode(200)
		.body("page", equalTo(2))
		
		.log().all();
    	 
     }
	
	@Test(priority = 1)
	public void createUsers() {
		
		HashMap<String ,String >  data = new HashMap<String,String> ();
		data.put("name","avinash");
		data.put("job", "student");
		
		id= given()
		 .contentType("application/json")
		 .body(data)
		
		 .when()
		 .post("https://reqres.in/api/users")
		 .jsonPath().getInt("id");
		
//		.then()
//		.statusCode(201)
//		.log().all();
		
		System.out.print("response id  "+id);
		 	
		
	}
	@Test(priority = 2,dependsOnMethods = "createUsers")
   public void updateUser() {
		HashMap<String ,String >  data = new HashMap<String,String> ();
		data.put("name","avinash");
		data.put("job", "automation engineer");
		
		  given()
		 .contentType("application/json")
		 .body(data)
		
		 .when()
		 .put("https://reqres.in/api/users/"+"id")
		 
		  .then()
		  .statusCode(200)
		  .log().all();
		 
   }
	@Test(priority = 3,dependsOnMethods = "updateUser")
	public void deleteUser() {
		HashMap<String ,String >  data = new HashMap<String,String> ();
		data.put("name","avinash");
		data.put("job", "automation engineer");
		
		  given()
		 .contentType("application/json")
		 .body(data)
		
		 .when()
		 .delete("https://reqres.in/api/users/"+"id")
		 
		  .then()
		  .statusCode(204)
		  .log().all();
		 
	}


}
