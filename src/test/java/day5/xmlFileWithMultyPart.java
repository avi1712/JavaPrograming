package day5;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.path.xml.XmlPath;

import java.io.File;
import java.security.AllPermission;

import org.hamcrest.core.AllOf;
import org.hamcrest.core.AnyOf;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.*;

public class xmlFileWithMultyPart {
/*	
	<customer>
    <firstName>Jane</firstName>
    <lastName>Doe</lastName>
    <email>jane.doe@example.com</email>
    <phone>1234567890</phone>
    </customer>

	*/

	
        public void testCreateCustomerWithSimpleXml() {
        	File requestFile = new File("src/test/resources/customer-request.xml");

        
        	
        	String responseBody = given()
        	        .contentType("application/xml")
        	        .body(requestFile)
        	.when()
        	        .post("/api/customers")
        	.then()
        	.body("customer.firstName", equalTo("Jane"))
            .body("customer.lastName", equalTo("Doe"))
        	.statusCode(201)
        	.extract()
        	 .asString();
   

        	XmlPath xmlPath = new XmlPath(responseBody);
        	String customerId = xmlPath.getString("customer.id");
        	System.out.println("Created Customer ID: " + customerId);


        	
        }
	

	    @Test
	    public void testCreateCustomerWithPdfAttachment() {
	        RestAssured.baseURI = "https://dummyapi.example.com";

	        File xmlFile = new File("src/test/resources/customer-request.xml");
	        File pdfFile = new File("src/test/resources/customer-info.pdf");

	        given()
	            .multiPart("customerData", xmlFile, "application/xml")
	            .multiPart("document", pdfFile, "application/pdf")
	            .accept("application/xml")  // Optional: expect XML response
	        .when()
	            .post("/api/customers")
	        .then()
	            .statusCode(201)
	            // Example validation if the response contains XML:
	            .body("customer.firstName", equalTo("Jane"))
	            .body("customer.phone", equalTo("1234567890"))
	            .header(" ","")
	            .cookie("","");
	            
	            
	    
	}
	    
	    
	    


}

