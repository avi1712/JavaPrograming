package day7;

import org.testng.Assert;
import org.testng.annotations.Test;

import groovyjarjarantlr4.v4.runtime.atn.SemanticContext.AND;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matcher.*;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ResponseOperation {

@Test
public void test() {
	
	Response response=given()
	
	
	
	.when()
	//.get("http://localhost:3000/name")

	.get("http://localhost:3000/data");
	
	
	 List<Map<String,Object>> result = response.jsonPath().get("header.menu");
	//response.then().log().all();
	System.out.println(result.size());
	// validate each element in a menu or map or "JSON" array is not null
	for(int i=0; i<result.size();i++) {
		Map<String, Object> map = result.get(i);
		//System.out.println(map+"   map");
		
			Set<String> keys = map.keySet();
			for(String key:keys) {
			//	System.out.println(map.get(key)+"   mapElements");
				Assert.assertNotNull(map.get(key));	
			}
			
		
		
	}
	
// All menu names
	
	List<String> menuName = result.stream().map((n)-> (String) n.get("name")).collect(Collectors.toList());
	
	
	List<Map<String,Object>> pageSection=response.jsonPath().get("page_sections");
	//get section title and sequence 
	
	Map<String, Object> data = pageSection.stream().collect(Collectors.toMap((n)->(String)n.get("section_title"), (n)->n.get("sequence")));
	
			          
	Map<String, Object> mapData = pageSection.stream().collect(Collectors.toMap(
			(n)->(String)n.get("section_title"), 
			(n)->((List)n.get("items")).size()
			));
 
//	
      
  
	Stream pagedata = pageSection.stream()
  .flatMap(n -> ((List) n.get("items")).stream());
	
	Object map = pagedata.collect(Collectors.toList());
  
 // System.out.println(pagedata);
  
//               for(Map map:result) {
//            	  // System.out.println(map);
//            	  String name=(String) map.get("name");
//            	  System.out.print(name);
//            	 Set<Entry<String , Object>> entry = map.entrySet();
//            	 for( Entry en:entry) {
//            		 System.out.println(en.getValue());
//            	 }
//            	 
//            	
//               }
	
	List<Map<String, Object>> sections = 
		    response.jsonPath().getList("page_sections");
	
	boolean allTitlesPresent = sections.stream()
	        .flatMap(section -> ((List<Map<String, Object>>) section.get("items")).stream())
	        .allMatch(item -> item.get("title") != null);
	Assert.assertTrue(allTitlesPresent);
	
	List<String> titleList = sections.stream().flatMap((n)->((List<Map<String, Object>>) n.get("items")).stream())
                     .map((n)->(String)n.get("title")).collect(Collectors.toList());
	
	System.out.println(titleList);

	// Menu Array validation
	
  int size=result.size();
	
	

	for(int i=0;i<size;i++) {
		
		Object name = response.jsonPath().get("header.menu["+i+"].name");
		Assert.assertNotNull(name);
		Object menu_link = response.jsonPath().get("header.menu["+i+"].menu_link");
		Assert.assertNotNull(menu_link);
		Object slug = response.jsonPath().get("header.menu["+i+"].slug");
	//	System.out.println(slug);
		Assert.assertNotNull(slug);
		
		
	}
	
	
	// page section validation
	int sectionSize= sections.size();
	
	for(int i=0 ; i<sectionSize;i++) {
		
	List<Map> itemList= response.jsonPath().get("page_sections["+i+"].items");
	int itemSize= itemList.size();
	System.out.println(itemSize+"   size");
	for(int j=0;j<itemSize;j++) {
		
		String title=response.jsonPath().get("page_sections["+i+"].items["+j+"].title");
	//	System.out.println(title);
		Assert.assertNotNull(title);
	}
	}
	
	
	
	// Validate All post_url Starts With https
	boolean validUrls = sections.stream()
	        .flatMap(section -> ((List<Map<String, Object>>) section.get("items")).stream())
	        .allMatch(item -> item.get("post_url").toString().startsWith("https"));

	Assert.assertTrue(validUrls);
	
	// count total no. of items
	long totalItems = sections.stream()
	        .flatMap(section -> ((List<Map<String, Object>>) section.get("items")).stream())
	        .count();

	System.out.println("Total Items: " + totalItems);

//	Validate At Least One Premium Article Exists
	
	boolean premiumExists = sections.stream()
	        .flatMap(section -> ((List<Map<String, Object>>) section.get("items")).stream())
	        .anyMatch(item -> "yes".equals(item.get("is_premium")));

	Assert.assertTrue(premiumExists);
// validate count premium and non premium
	
	Map<String, Long> premiumCount = sections.stream()
	        .flatMap(section -> ((List<Map<String, Object>>) section.get("items")).stream())
	        .collect(Collectors.groupingBy(
	                item -> item.get("is_premium").toString(),
	                Collectors.counting()
	        ));

	System.out.println(premiumCount);

//no duplicate article id
	
	List<String> ids = sections.stream()
	        .flatMap(section -> ((List<Map<String, Object>>) section.get("items")).stream())
	        .map(item -> item.get("id").toString())
	        .collect(Collectors.toList());

	boolean noDuplicates = ids.size() == new HashSet<>(ids).size();

	Assert.assertTrue(noDuplicates);
	
	
	
//	Validate Editorial Section Contains Only childsection = "Editorials"
			boolean editorialValid = sections.stream()
			        .filter(section -> "WIDGET_WITH_LOGO".equals(section.get("block_type")))
			        .flatMap(section -> ((List<Map<String, Object>>) section.get("items")).stream())
			        .allMatch(item -> "Editorials".equals(item.get("childsection")));
			System.out.println(editorialValid+" editorialValid");
			Assert.assertTrue(editorialValid);

			
	//		If is_paywall = yes
	//				Then is_premium must also be yes

					boolean paywallLogicValid = sections.stream()
					        .flatMap(section -> ((List<Map<String, Object>>) section.get("items")).stream())
					        .allMatch(item -> {
					            if ("yes".equals(item.get("is_paywall"))) {
					                return "yes".equals(item.get("is_premium"));
					            }
					            return true;
					        });

					Assert.assertTrue(paywallLogicValid);
					
		//			Validate Latest Article Has Highest Modified Date
					Optional<Map<String, Object>> latestArticle = sections.stream()
					        .flatMap(section -> ((List<Map<String, Object>>) section.get("items")).stream())
					        .max(Comparator.comparing(item -> item.get("post_modified").toString())); //max always require comparator , not string 

					System.out.println("Latest Modified: " + latestArticle.get().get("title"));
					
		//    counting every widget block post type used			
					Map<Object, Long> data1 = sections.stream().collect(Collectors.groupingBy(n->n.get("block_type"),Collectors.counting()));
					
					System.out.println("Latest "+data1);
					
					
			
					
}

}
