package day3;

import static io.restassured.RestAssured.*;
import static	io.restassured.matcher.RestAssuredMatchers.*;
import static	org.hamcrest.Matchers.*;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class HeadersAndCookies {
	
	@Test
	
	public void testHeaders() {
		
		
		given()
		
		
		.when()
		.get("https://www.google.com/")
		
		.then()
		.statusCode(200)
		.header("Content-Type","text/html; charset=ISO-8859-1")
		.header("Content-Encoding","gzip")
		.header("Server","gws")
		
		//.cookie("AEC", "AVcja2cA6knw297PYYsqprt9KEJSetXZUs6RsIfOc3JdslhwiKpwVyIgRGw"); //its dynamic so it will fail means it is passing
		//.log().headers(); // all() get all cookies and header and response all details 
		//.log().body();
		//.log().cookies();
		//.log().status();
		.log().all();
		
	}
	
	
	@Test
	public void testPrintCookies() {
		
   Response res =  given()
		
		
		.when()
		.get("https://www.google.com/");
		
		String cookies = res.getCookie("AEC");
		
		System.out.println("cookies---"+ cookies);
		
	}
	
	@Test
	
	public void getAllCookiesInfo() {
		
		 Response res =  given()
					
					
					.when()
					.get("https://www.google.com/");
		             
		 
		     Map <String , String> allCookies = res.getCookies();
		     
		     
		     Set<String> keys = allCookies.keySet();
		     
		     for(String key:keys) {
		    	 String value=  res.getCookie(key);
		    	 
		    	 
		    	 System.out.println(key +" value "+value);
		     }
			 
		 
	}
	
	
        @Test
		public void printHeaders() {
        	
			Response res=given()
			
			.when()
			.get("https://www.google.com/");
			
			Headers myheaders = res.getHeaders();
			
			for(Header hd:myheaders) {
				System.out.println(hd.getName()+"  >---->>> "+hd.getValue());
			}
		}
	 
      

}
