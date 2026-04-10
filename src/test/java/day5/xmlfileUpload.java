package day5;

import java.io.File;
import java.io.FileInputStream;
import java.lang.System.Logger;

import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;


import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static	io.restassured.matcher.RestAssuredMatchers.*;
import static	org.hamcrest.Matchers.*;
import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

public class xmlfileUpload {
	//java -jar file-upload-RestAPI.jar  command for manual file upload and download , this jar should be system then 
	// hit http://localhost:8080/ in browser
	
	String path = System.getProperty("user.dir");

	org.slf4j.Logger	logger= LoggerFactory.getLogger(xmlfileUpload.class);
	//File xmlfile = new File(path+"‪/xmlFileUpload.xml");
	
	String cleanPath = (path + "/xmlFileUpload.xml").replaceAll("[^\\x20-\\x7E]", "");
	File xmlfile = new File(cleanPath);
	
	
    @Test
	public void fileUploadAndValidateXml() {
    	
    	if (!xmlfile.exists()) {
            logger.error("File not found: " + xmlfile.getAbsolutePath());
            throw new RuntimeException("File not found");
        }

        logger.info("Uploading file: " + xmlfile.getAbsolutePath());

    
    	given()
    	.multiPart("file",xmlfile)  // in case of 2 file , same method will use 2 times -- and key will be "files"
    	
    	//in  case of multifile we can store in file array but this may not work for all kind of api 
    	// File filearr[]= {file1 , file 2}-------------.multiPart("file",filearr)
    	
    	.contentType("multipart/form-data")
    	
    	.body(xmlfile.toString())
    	
    	.when()
    	.post("http://localhost:8080/uploadFile")
    	
    	
    	.then()
    	.statusCode(200)
    	.body("fileName",equalTo("xmlFileUpload.xml"))
    	// in case of multiple fiel 
    	//.body("[0].fileName",equalTo("xmlFileUpload.xml"))
    	//.body("[1].fileName",equalTo("xmlFileUpload.xml"))
    	.log().all();
    	
    	
    }
    
    @Test
    public void fileDownload() {
    	
    	given()
    	.when()
    	.get("http://localhost:8080/downloadFile/xmlFileUpload.xml")
    	
    	.then()
    	.statusCode(200)
    	.log().all();
   
    }
    
    @Test
    public void test() {
    	
    	
    	
    	String path = System.getProperty("user.dir");
    	System.out.println(path);
    	logger.debug("getting user directory");
    	
    	
    }
	
	

}
