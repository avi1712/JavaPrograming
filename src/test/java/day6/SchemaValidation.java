package day6;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
//import static io.restassured.module.jsv.XmlSchemaValidator.*;

public class SchemaValidation {
	
	
	
	
	
	public void jsonSchemaValidator() {
		
		

		        given()
		            .baseUri("https://dummyapi.example.com")
		        .when()
		            .get("/users/123")
		        .then()
		            .statusCode(200)
		            .assertThat()
		            .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"));
		    }
		

	//matchesJsonSchemaInClasspath() loads the schema file from src/test/resources.

	//If the JSON response doesn’t match schema, test fails with detailed errors.
	
	
	 public void validateCustomerXmlSchema() {
	        given()
	            .baseUri("https://dummyapi.example.com")
	            .accept("application/xml")
	        .when()
	            .get("/api/customers/123")
	        .then()
	            .statusCode(200);
	          //  .body(matchesXsdInClasspath("schemas/customer.xsd"));  // Validate against XSD
	    }
	
	
	
	
		
	}


