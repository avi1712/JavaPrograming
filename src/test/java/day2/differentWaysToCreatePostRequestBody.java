package day2;
import static io.restassured.RestAssured.*;
import static	io.restassured.matcher.RestAssuredMatchers.*;
import static	org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.Test;

import jsonObject.Pojoclass;

import  org.json.JSONObject;
import org.json.JSONTokener;





public class differentWaysToCreatePostRequestBody {
	String id;
	
	@Test (priority = 0)
	
	public void postDataUsingHashMap() {
		
		HashMap data = new HashMap<>();
		
		data.put("name","Alice Johnson");
		data.put("location","New York");
		data.put("phone_no","555-1234");
		
		//String coursear[] = {"Mathematics","Physics","Computer Science"};
		
		List<String>coursear= Arrays.asList("Mathematics","Physics","Computer Science");
		
		data.put("courses",coursear);
		
		id=given()
				//.auth()
				//.basic(id, id)
				//.oauth2(id);
		.contentType("application/json")
		.body(data)
		
	   .when()
	   .post("http://localhost:3000/students")
	   
	   
	   .then()
	   .body("name", equalTo("Alice Johnson"))
	   .body("location", equalTo("New York"))
	   .body("phone_no", equalTo("555-1234"))
	   .body("courses", hasItems("Mathematics","Physics","Computer Science"))
	

//	   .body("courses[0]",equalTo("Mathematics") )
//	   .body("courses[1]",equalTo("Physics") )
//	   .body("courses[2]",equalTo("Computer Science") )
	   .header("Content-Type","application/json")
	   .log().all()
	   .extract().path("id");
   System.out.println(id);  
	
	}
	//using org.json
//	@Test(priority = 0)
	public void postDataUsingJSONObject() {

		JSONObject data = new JSONObject();
		
		data.put("name","Alice Johnson");
		data.put("location","New York");
		data.put("phone_no","555-1234");
		
		String coursear[] = {"Mathematics","Physics","Computer Science"};
		
	//	List<String>coursear= Arrays.asList("Mathematics","Physics","Computer Science");
		
		data.put("courses",coursear);
		
		id=given()
		.contentType("application/json")
		.body(data.toString())
		
	   .when()
	   .post("http://localhost:3000/students")
	   
	   
	   .then()
	   .body("name", equalTo("Alice Johnson"))
	   .body("location", equalTo("New York"))
	   .body("phone_no", equalTo("555-1234"))
	   //.body("courses", hasItems("Mathematics","Physics","Computer Science"))
	

	   .body("courses[0]",equalTo("Mathematics") )
       .body("courses[1]",equalTo("Physics") )
	   .body("courses[2]",equalTo("Computer Science") )
	   .header("Content-Type","application/json")
	   .log().all()
	   .extract().path("id");
   System.out.println(id);  
	}
	
	
	@Test
	public void postDataUaingExternalJSONFile() throws FileNotFoundException {
		//C:\Users\Avinash\eclipse-workspace\apiautomation\body.json
		
		File file = new File("./body.json");
		FileReader fr = new FileReader(file);
		JSONTokener tr = new JSONTokener(fr);
		
		JSONObject data = new JSONObject(tr);
		
		id=given()
		.contentType("application/json")
		.body(data.toString())
		
	   .when()
	   .post("http://localhost:3000/students")
	   
	   
	   .then()
	   .body("name", equalTo("Alice Johnson"))
	   .body("location", equalTo("New York"))
	   .body("phone_no", equalTo("555-1234"))
	   //.body("courses", hasItems("Mathematics","Physics","Computer Science"))
	

	   .body("courses[0]",equalTo("Mathematics") )
       .body("courses[1]",equalTo("Physics") )
	   .body("courses[2]",equalTo("Computer Science") )
	   .header("Content-Type","application/json")
	   .log().all()
	   .extract().path("id");
   System.out.println(id);
		
		
	}
	

	
	
	
	@Test
	public void postDataUsingPojoClass() {
		
		String courses[]= {"Mathematics","Physics","Computer Science"};
		
		Pojoclass data= new Pojoclass();
		data.setPhone_no("555-1234");
		data.setLocation("New York");
		data.setName("Alice Johnson");
		data.setCourses(courses);
		
		given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.post("http://localhost:3000/students")
		
		
		
		.then()
		.statusCode(201)
		.body("name", equalTo("Alice Johnson"))
		.body("location", equalTo("New York"))
		.body("phone_no", equalTo("555-1234"))
		
		.body("courses[0]",equalTo("Mathematics") )
	    .body("courses[1]",equalTo("Physics") )
		.body("courses[2]",equalTo("Computer Science") )
		.header("Content-Type","application/json")
		   .log().all();
		
		
	}

	
	
 
	@Test(priority = 1 )
	public void delete() {
		
		given()
		
		.when()
		.delete("http://localhost:3000/students/"+1)
		
		.then()
		.statusCode(200)
		.log().all();
		
		
		
	}

}
