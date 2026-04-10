package practice;


import java.text.Collator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hamcrest.Matcher;
import org.testng.annotations.Test;


import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.matcher.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

public class StreamsApi {
	 
	
	 
	 @Test
	 public void steam1() {
		 ArrayList<String> listd = new ArrayList<String>(Arrays.asList("shyamaji","rama","rama1","shayam","rama"));
		 
		List<String> data = listd.stream()
		 .filter(n-> n.length()>4)
		 .map(n-> n.toUpperCase())
		 .distinct()
		 .sorted()
		  .collect(Collectors.toList());
		
		System.out.println(data);
		 
	 }
	 @Test
	 public void steamTest() {
		
 Response response = given()
		 .when()
		 .get("http://localhost:3000/students");
 
 
            
 
                       List<Map<String ,Object>>data = response.jsonPath().getList("");
                       
//                       List<String> lee_data = data.stream().filter(n-> "Catherine Lee".equals(n.get("name")))
//                    		                                   .map(n->  (List<String>)n.get("courses"))
//                    		                                   .findFirst()
//                    		                                   .orElse(Collections.emptyList());
                       
                       
                       
                      List<Object> count = data.stream().filter(n-> "New York".equals(n.get("location")))
                                    .map(n-> n.get("name"))
                                    .collect(Collectors.toList());
                                 //   .count();
                                    
                                
                       
                   //    System.out.println(lee_data);
                       
                       System.out.println(count);
 
       
                  //     assertThat(lee_data, hasItems("Biology", "Chemistry","English"));
         
      
	 }

    @Test
     public void test11() {
    	String[] status = {"pass", "fail", "pass", "pass"}; // stream work with collection but can be used in array like 
    	
              long counta= Arrays.stream(status).filter(n->"pass".equals(n)).count();
              
              System.out.println(counta);
              
             Object[] ar= Arrays.stream(status).distinct().toArray();
             
             System.out.println(Arrays.toString(ar));
              
     }
    
    
    
    
  //  We use flatMap() when each element contains a collection,
  //  and we want a single stream of all inner elements.
	
    @Test
    public void CountwordfrequencyusingStream() {
    	String s[]= {"avinash", "is ","the ","nam e ","name"};
    	
    	Map<String, Long> data = Arrays.stream(s).map((n)->n.toLowerCase().trim())
    			.map((n)->n.replaceAll("\\s+", ""))
    			.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
    	System.out.println(data);
    	
    }
    
    @Test
    public void removeBlankSpace() {
    	String s[]= {"avinash"," ", "is ","the ","nam e ","name"};
    	List l=Arrays.stream(s).filter((n)-> !n.isBlank()).collect(Collectors.toList());
    	
    	System.out.println(l.toString());

    }
    /*
    | Lambda                            | Method Reference    |
    | --------------------------------- | ------------------- |
    | `(a, b) -> Integer.compare(a, b)` | `Integer::compare`  |
    | `(a, b) -> a.compareTo(b)`        | `String::compareTo` |
    | `size -> new String[size]`        | `String[]::new`     |

    Optional is a class have following methods
    isPresent()
    get()
    orElse()
    map()
    
    Optional is a final class designed to safely represent “value or no value”.
    
    Why reduce() returns Optional sometimes
Optional<Integer> result =
        Arrays.stream(new int[]{})
              .boxed()
              .reduce(Integer::sum);

👆 Stream is empty
👉 No identity
👉 No result
👉 Java returns Optional.empty()
*/
    @Test
    public void removeNullValue() {
    	String s[]= {"avinash",null, "is ","the ","nam e ","name"};
    	Object[] ar = Arrays.stream(s).filter(n->n!=null)
    			.filter(n->!n.isBlank())
    			.toArray(size->new String[size]);
    System.out.println(Arrays.toString(ar));
    }
    
    @Test
    public void maxAndMin() {
    	
    int[] arr = {10, 5, 20, 8};
    int d=	Arrays.stream(arr).max().getAsInt();
    int c=Arrays.stream(arr).boxed().max((a ,b)-> Integer.compare(a, b)).get();
    int e=Arrays.stream(arr).boxed().reduce(0, (a,b)-> a+b);
    int i=Arrays.stream(arr).boxed().reduce(0, (a,b)-> a>b ? a :b);
    int f=Arrays.stream(arr).boxed().reduce(Integer.MAX_VALUE, Integer::min);
    int g=Arrays.stream(arr).boxed().reduce(0, Integer::max);
    int h=Arrays.stream(arr).boxed().reduce(0,Integer::sum);
    double j=Arrays.stream(arr).average().getAsDouble();
    System.out.println(d+" max");
    System.out.println(c+" max");
    System.out.println(e+ "sum");
    System.out.println(i+" max");
    System.out.println(f + " min");
    System.out.println(g+ "  max");
    System.out.println(j+" average");
    }
    
    @Test
    public void findDuplicates() {
    	String ar [] = {"ram1","shyam","rama","ram1","avinash"};
    	ArrayList<String> list = new ArrayList(Arrays.asList(ar));
    	LinkedHashSet<String> set = new LinkedHashSet();
//    List<String> duplicate = list.stream().filter(a->!set.add(a)).collect(Collectors.toList());
//    	  System.out.println(duplicate+" duplicate");
//    	  
    	//Object[] ar1 = list.stream().filter(a->!set.add(a)).toArray(size->new String[size]);
    	//  System.out.println(Arrays.toString(ar1)+" duplicate");
    	  
    	  //unique
    	List list1=  list.stream().map(a-> a).distinct().collect(Collectors.toList());
    	  System.out.println(list1);
    }
    @Test
    public void sumOfEvenNo() {
    	int[] arr = {10, 5, 20, 7};
   int sum= Arrays.stream(arr).filter(n-> n%2==0).reduce(0,Integer::sum);
 //  Arrays.stream(arr).filter(n-> n%2==0).sum();
    	System.out.print(sum);
    }
    @Test
    public void sortByLength() {
    	String ar [] = {"ram1","shyam","rama","ram1","avinash"};
    	ArrayList<String> list = new ArrayList(Arrays.asList(ar));
    List<String> list1 = list.stream().sorted(Comparator.comparing(s->s.length())).toList();
	System.out.print(list1);
//	List<String> list2 = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());       // wihtoud by length
	//System.out.print(list2);
	List<String> list3 = list.stream()
	        .sorted(Comparator.comparing((String s) -> s.length()).reversed())
	        .toList();
	System.out.print(list3);
    }
    
}
