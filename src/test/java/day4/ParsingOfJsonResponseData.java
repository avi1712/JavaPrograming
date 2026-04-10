package day4;

import static io.restassured.RestAssured.*;
import static	io.restassured.matcher.RestAssuredMatchers.*;
import static	org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.gson.JsonObject;

import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;


public class ParsingOfJsonResponseData {
	
	private static final String JsonArray = null;
	
	//node installer to get node.js and npm
	
	// step 1: npm install -g json-server
	
	//step 2:- just type json-server store.json at file location

	//json-server bookstore.json
	
	//http://localhost:3000/store
	
	@Test
	public void parseJson() {
		
		
		//Approach 1
		given()
		

	    .when()
	    .get("http://localhost:3000/store")
	    
	    
		 .then()
		 .statusCode(200)
		 .header("Content-Type", equalTo("application/json"))
		 
		 
		 .body("book[3].title", equalTo("The Art of War"))
		 .log().headers();
		
			
	}
	
	@Test
	public void parseJsonAndValidate() {
		
	

		
		 Response res = given()
		    .when()
		        .get("http://localhost:3000/store");
		 
		System.out.println(res.getStatusCode());
	    System.out.println(res.getContentType());
	    System.out.println(res.getDetailedCookies());
		System.out.println(res.getBody().asPrettyString());
		System.out.println(res.getHeaders());

	    String    authorName=res.jsonPath().get("book[3].author");
	    
	    String    bookName=res.jsonPath().get("book[4].title").toString();
	    
       //  res.jsonPath().getString("book[4].title");
	    Assert.assertEquals(authorName, "Sun Tzu");
	
	    Assert.assertEquals(res.getStatusCode(), 200);
	    
	    Assert.assertEquals(res.getHeader("Content-Type"),"application/json");
	    
	    Assert.assertEquals(bookName, "The Great Gatsby");
	    	
	}
	
	@Test
	public void parseJsonUsingJsonObject() {
		
Response res  =	given()
		
		.when()
		.get("http://localhost:3000/store");


      JSONObject ob = new JSONObject(res.asString());
      
      boolean status = false;
      double totalPrice=0;
      
      for(int i=0 ; i< ob.getJSONArray("book").length();i++) {
    	  
    	  String title=ob.getJSONArray("book").getJSONObject(i).get("title").toString();
    	  
    	   String price = ob.getJSONArray("book").getJSONObject(i).get("price").toString();
    	   
    	   Double bookPrice= Double.parseDouble(price);
    	   
    	    totalPrice=totalPrice+bookPrice;
    	    
    	    
    	  
    	  System.out.println(title);
    	  
    	  if(title.equalsIgnoreCase("A Brief History of Time")) {
    		 
    		  System.out.println(title);
    		  status=true;
    		  
    		  break;
    	  }
    	  
    	  
      }
      String formatted_total_price = String.format("%.2f", totalPrice);
      System.out.println("totalPrice  -->"+formatted_total_price);
      
      Assert.assertTrue(status);
      
      Assert.assertEquals(formatted_total_price, "32.48");
      	
		
	}
       
	@Test
	public void parseJsonUsingJsonArray() {
		
		
	  Response res = given()
		
		
		.when()
		.get("http://localhost:3000/0");                 
	  //JSONArray outerArray = new JSONArray(res.asString());

		// Access the inner array (first element of outer array)
		//JSONArray innerArray = outerArray.getJSONArray(0);
		
		
	  JSONArray js = new JSONArray(res.asString());
	  
	 String  	Firstname =js.getJSONObject(2).get("firstName").toString();
	 
	    String contact1= res.jsonPath().get("[0].[2].Contact[1]");
		
		Assert.assertEquals(Firstname, "Kuldeep");
		
		String contact = js.getJSONObject(2).getJSONArray("contacts").get(1).toString();
		
		Assert.assertEquals(contact, "8010476395");
		
		System.out.print(Firstname+" " +contact);
		res.jsonPath().get(contact);
		res.then()
		 //  .statusCode(allOf(greaterThanOrEqualTo(200), lessThan(300)));
		.statusCode(anyOf(equalTo(200), equalTo(300)))
		.time(lessThan(2000l))
		.body("message", equalTo("User created successfully"))
		.body("", containsString("created"));
        
        //  .statusCode(greaterThan(200))
          //.statusCode(lessThan(400));
	}
	
	@Test
	
	public void parseJsonUsingJsonArrayStudent() {
		
			
			  Response res = given() //  response in json array so create  object of json array
				
				
				.when()
				.get("http://localhost:3000/students");
		
		       JSONArray js = new JSONArray(res.asString());
		     String name=        js.getJSONObject(0).get("name").toString();
		     
		    String course=js.getJSONObject(0).getJSONArray("courses").get(1).toString();
		     System.out.println(course);
		
	}
       
}
