package day3;
import static io.restassured.RestAssured.*;
import static	io.restassured.matcher.RestAssuredMatchers.*;
import static	org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class pathAndQuryParameter {
	
	//https://reqres.in/api/users?page=2
	//https://api.restful-api.dev/objects?id=3&id=5&id=10

	@Test
	public void testQueryAndPathParameter() {
		
		
		given()
		.pathParam("myPath", "objects")
		.queryParam("id",3)
		.queryParam("id",5)
		.queryParam("id",10)
		
		
		.when()	
		.get("https://api.restful-api.dev/{myPath}")
		
		.then()
		.statusCode(200)
		.log().all();
	}
	
	@Test
	public void testQueryParaterandPath() {
		
		given()
		.pathParam("myPath", "users")
		.pathParam("channel_id", "8")
		.queryParam("page", "2")

		
		.when()
		.get("https://reqres.in/api/{myPath}/{channel_id}")
		
		.then()
		.statusCode(200)
		.log().all();
	}
	
}
