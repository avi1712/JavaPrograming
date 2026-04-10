package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

import org.testng.annotations.Test;

public class programming {
	
	@Test
	public void emailpatternRezex() {
		String email = "avi3k16@gmail.com";
		String rgexPattern= "^[a-zA-Z0-9_.%+-]+@[a-zA-Z0-9_.-]+\\.[a-zA-Z]{2,}$";//avi3k16+@gmail+.com
		//String regex = "^(?!.*\\.\\.)[A-Za-z0-9._%+-]{1,64}@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"; INDUSTRY LEVEL
		boolean status=Pattern.matches(rgexPattern, email);
		System.out.println(status);
	}
	
	
	@Test
	public  void occuranceOfCharacter() {
        System.out.println("Try programiz.pro");
    String s1="loglohtt";
    LinkedHashSet<Character>set = new LinkedHashSet();
    LinkedList<Character>list= new LinkedList();
   for(int i=0 ; i< s1.length(); i++){
    set.add(s1.charAt(i));
    }
     
       for( char ch:set){
             int count=0;
          for(int i =0 ; i<s1.length();i++){
              
               if(ch==s1.charAt(i)){
               count++;
           }
          }
          System.out.println(ch+"----- "+count);
           if(count==1){
           list.add(ch);
       }
       }
       System.out.println(list.get(0));
   
   
}
	
	@Test
	public void occuranceOfword() {
        System.out.println("Try programiz.pro");
    String s1="I AM AVINASH AND I ALWAYS REST AND KUMAR";
    
    String ar[]=s1.split(" ");
    LinkedHashSet<String>set = new LinkedHashSet();
   
   for(int i=0 ; i< ar.length; i++){
    set.add(ar[i]);
    }
     
       for( String s:set){
             int count=0;
          for(int i =0 ; i<ar.length;i++){
              
               if(s.equals(ar[i])){
               count++;
           }
          }
          System.out.println(s+"----- "+count);
        
       }
       }
      
  
	
	
	
	// String
		//1> Avinash kumar is a good boy  --> reverse ---boy good a is kumar Avinash
		
		@Test
		public void reverseString() {
			
			String  se = "Avinash kumar is a good boy";
			String[] ar = se.split(" ");  
			
//			for(int i=ar.length-1 ; i>=0; i--) {
//				
//				System.out.print(ar[i]+" ");
//				
//			}
			
		    String s="Avinash kumar";
		    
		    //  for(int i=s.length()-1 ; i>=0 ; i--){
		          
		        //  System.out.print(s.charAt(i));
		    //  }
		      
		  //  String arr[]= s.split("");
		    
//		    for(int i=arr.length-1;i>=0;i--){
//		        System.out.print(arr[i]);
//		    }
		    
		   StringBuffer sf = new StringBuffer(s);
		  //StringBuffer rev= sf.reverse();
		   System.out.println(sf.reverse());
		   
		}
		
		@Test
		public void reverseAtSameposition() {
			
			String s="Avinash kumar is a good boy";
			String arr[]=s.split(" ");
			
			
			String ful="";
			for(int i=0 ; i<arr.length;i++) {
				
				String rev="";
				
				for(int j=(arr[i].length()-1);j>=0;j--) {
					
					 rev=rev+arr[i].charAt(j);
					
				}
				
				
				ful=ful+rev+" ";
				
			}
			
			System.out.print(ful+" ");
			
			
		}
		
		@Test
		  public  void reverseStringAndChar() {
		        System.out.println("Try programiz.pro");
		        
		    String s="Avinash kumar is a good boy"; //yob doog a si ramuk hsanivA 
		    String arr [] = s.split(" ");
		    String ful="";
		    for(int i=arr.length-1; i>=0 ;i--){
		        String rev="";
		        for(int j=arr[i].length()-1; j>=0;j--){
		            //System.out.print(arr[i].charAt(j));
		            
		          rev=rev+arr[i].charAt(j);
		        }
		        
		       ful=ful+rev+" "; 
		    }
		    
		    System.out.print(ful);
		    }
		
		
		@Test
		public  void pallandrome() {
	        System.out.println("Try programiz.pro");
	        
	    String s="madam";
	    String rev="";
	    for(int i=s.length()-1; i>=0;i--){
	       rev=rev+s.charAt(i);
	        
	    }
	    System.out.println(rev);
	    if(s.equals(rev)){
	        System.out.println(s +" is pallandrome");
	    }
	    }
		
		@Test
		public  void vowelAndConsonent() {
	        System.out.println("Try programiz.pro");
	        
	    String s="madamji you";
	    s=s.replace(" ", "");
	   
	    char [] vowel = {'a','e','i','o','u'};

	   for(int i=0; i<s.length();i++){
	       boolean vo=false;
	       for( char v:vowel){
	           if(Character.toLowerCase(s.charAt(i))==v){
	        	  
	           vo=true;
	           break;
	          
	           }
	          
	           
	       }
	        if(vo==true){
	            System.out.println(s.charAt(i)+ " is vowel");   
	           }else{
	               System.out.println(s.charAt(i)+ " is not vowel");
	           }
	       
	       
	   }
	   
		}
	   
		@Test
	   public static void checkAnagram() {
	        System.out.println("Try programiz.pro");
	        
	    String s1="listen";
	    String s2 = "Silent";
	    s1=s1.replaceAll("\\s","").toLowerCase();
	    s2=s2.replaceAll("\\s","").toLowerCase();
	    char []ar1=s1.toCharArray();
	    char [] ar2 = s2.toCharArray();
	    
	    Arrays.sort(ar1);
	    Arrays.sort(ar2);                                       // importent
	    System.out.println(ar1);
	     System.out.println(ar2);
	     
	    if (Arrays.equals(ar1, ar2)) {                             // importent
	            System.out.println("The strings are anagrams.");
	        } else {
	            System.out.println("The strings are NOT anagrams.");
	        }
	   
	    
	    
	}
		
		
		@Test
		public  void occuranceOfCharachter() {
	        System.out.println("Try programiz.pro");
	        
	    String s1=" Sentences ";
	    s1=s1.replaceAll("\\s","").toLowerCase();
	    
	    char ar[]= s1.toCharArray();
	    LinkedHashSet <Character> set = new LinkedHashSet();
	    
	    for(int i=0 ; i<ar.length;i++){
	        set.add(ar[i]);
	    }
	       
	        for(char c:set){
	         int count=0;
	            for(int i=0 ; i<ar.length; i++){
	                
	                if(c==ar[i]){
	                count++;
	            }
	            }
	            System.out.println(c+" -- "+count);
	            
	            
	            
	        }
	    
	    }
		
		@Test
		public void test() {
			String s = "sentences";
			
			String first = s.substring(0).toUpperCase();
			String second = s.substring(1, first.length()-1);
			
			
			String result = first+second;
			
			System.out.println(s.substring(0,1).toUpperCase()+s.substring(1).toLowerCase());
			
			
			
			
		}
		
		@Test
		public void titleCase() {
	        System.out.println("Try programiz.pro");
	        
	    String s1=" login with valid credentials "; //Title case- Login With Valid Credentials   
	    s1=s1.trim().toUpperCase();
	    
	    System.out.println(s1);
	String ar[] = s1.split(" ");
	String s=" ";
	for(int i=0;i<ar.length;i++){
	    
	   // for(int j=0 ;j<ar[i].length();j++){
	        
	     s= s+ar[i].charAt(0)+ar[i].substring(1).toLowerCase()+" ";
	       
	        
	   // }
	}
	  System.out.println(s);  
	}
		
		@Test
		 public  void camelCase() {
		        System.out.println("Try programiz.pro");
		        
		        System.out.println("Try programiz.pro"); //camel case- //loginWithValidCredentials 
		        
		    String s1=" login with valid credentials ";
		   
		    s1= s1.trim().toUpperCase();
		    String ar[] = s1.split(" ");
		    String s="";
		    
		    for(int i=0 ;i<ar.length;i++){
		    s=s+ar[i].charAt(0)+ar[i].substring(1).toLowerCase()+" ";
		    }
		    System.out.println(s);
		    String s2 =""+s.charAt(0);
		    String str=s2.toLowerCase()+s.substring(1);
		    
		    System.out.println(str.replaceAll("\\s",""));
		    }
		
		@Test
	    public void spaceSeprateword() {
	        System.out.println("Try programiz.pro");
	        
	        System.out.println("Try programiz.pro"); //camel case- //loginWithValidCredentials 
	        
	    String s1="loginWithValidCredentials";
	    
	   s1= s1.replaceAll("([A-Z])"," $1");
	   
	   System.out.println(s1);
	    }	
		
		   public  void extractDigit() {
		        System.out.println("Try programiz.pro");
		        
		        
		        
		    String s1="login23E4With4455Valid234Credentials12345";
		    
		   s1= s1.replaceAll("([(a-zA-Z)])","");
		   
		   System.out.println(s1);
		    }
		   
		   @Test
		   public void sepeateAlphabetanddigitSpecialChar() {//LEARN -- JAVA DOES NOT ALLOW EXPRESSION BUT IT ALLOWS CONDITION 
			   //EACH CONDITON SHOULD BE SEPRATE
		        System.out.println("Try programiz.pro");
		        
		        
		        
		    String s1="login23wi8th@At,";
		    
//		   for(int i=0 ; i< s1.length(); i++){
//		     char ch=  s1.charAt(i);
//		      if((ch>='a'&& ch<='z') || (ch>='A'&& ch<='Z')){
//		          System.out.println(s1.charAt(i)+"--alphabet");
//		      }else if(ch>='0'&&ch<='9'){
//		          System.out.println(s1.charAt(i)+"--digit");
//		      }else{
//		          System.out.println(s1.charAt(i)+"--specialLetter");
//		      }
//		   }
		   
		   String s2=s1.replaceAll("[a-zA-Z]", "");
		   
		   System.out.print(s2);
		
		   }
		   
		   @Test
		   public void convertarrlistToArrays() {
			   String[] array = { "Selenium", "JUnit", "TestNG" };
             
		        // Convert to List
		        List<String> list = Arrays.asList(array);
		        
		        ArrayList<String> modifiedList = new ArrayList<String>(list);
		      //  modifiedList.addAll(list);
		        
		        for(String l:modifiedList) {
		        	System.out.println(l);
		        }
		          //String[] arr = new String[0];  
		       String [] arr = modifiedList.toArray(new String[0]); // here 0 is not index its a initial length of arrays
/*		       int[] i = new int[] { 1, 2, 3, 4, 5 }; // in this case do not mention the size of an array;
		       int [] j= new int [5];
		       int [] k = {1,2,3,4,5};    */
		       
		      arr[2]="maven";
		       
		       for(int i=0;i<arr.length;i++) {
		    	   System.out.println(arr[i]  + " array");
		       }
		       
		       
		   }
		   @Test
		   public void reversStringUsingStringBuffer() {
			   System.out.println("Try programiz.pro");
		        String s = "my name is Avinash kumar";
		        StringBuffer sf= new StringBuffer(s);
//		        sf.reverse();                       
//		        System.out.println( sf);
		       String s1= sf.reverse().toString();// directly not able to convert to String from String buffer so toString is required
		       System.out.println( s1);
		       sf.delete(0, 3);
		       System.out.print(sf);       // work directly with reference
		   }
		   
		   
	//	public void    
		   
		   
		   
		
		

/*

| Syntax     | Meaning                  | Example |
| ---------- | ------------------------ | ------- |
| `[abc]`    | Matches `a`, `b`, or `c` |         |
| `[^abc]`   | Not `a`, `b`, or `c`     |         |
| `[a-z]`    | Any lowercase letter     |         |
| `[A-Z]`    | Any uppercase letter     |         |
| `[0-9]`    | Any digit                |         |
| `[a-zA-Z]` | Any letter               |         |

*/





//Basic String Programming Questions
//Reverse a String
//
//Check if a String is a Palindrome
//
//Count vowels and consonants in a String
//
//Check if two Strings are Anagrams
//
//Count occurrences of each character in a String
//
//Remove duplicate characters from a String
//
//Convert String to Title Case / Camel Case
//
//Find first non-repeating character
//
//Extract digits from a String
//
//Replace all spaces with a given character (e.g., '_')
//
//🔧 Intermediate String Questions for Automation Scenarios
//Validate Email Address Format using Regex
//
//Validate Password Strength (length, uppercase, digit, special char)
//
//Extract Query Parameters from URL
//
//Mask sensitive data (e.g., credit card or SSN)
//
//Parse a log message to extract timestamp, level, and message
//
//Compare keys in two JSON strings
//
//Count word frequency in a string or paragraph
//
//Find common characters between two strings
//
//Split a multiline string and process each line
//
//Check if a String contains only alphabets, digits, or special chars
//
//⚙️ Real-world Automation Test Use Cases
//Convert test case name to a method name
//e.g., "Login with valid user" → test_login_with_valid_user
//
//Sanitize input to prevent XSS or injection
//e.g., Remove or escape <, >, "
//
//Compare API response values (strings) ignoring whitespaces and case
//
//Generate dynamic usernames/emails using timestamp in string
//
//Extract status/error code from JSON/XML responses
//
//Validate date/time format in string logs or responses
//
//Count number of passed/failed test cases in a test result string
//
//Replace all HTML tags in a string (strip HTML)
//
//Check if string starts/ends with specific keyword (e.g., in API URL validation)
//
//Build XPath or CSS selectors dynamically from string templates


	@Test
	public void campareTwoString() {
		String s =" Aviansh ";
		String s1=" Rohasn ";
		s=s.replaceAll("\\s","").trim().toLowerCase();
		s1=s1.replaceAll("\\s", "").trim().toLowerCase();
		
		System.out.print(s +" " +s1);  
	char ar []=	s.toCharArray();
	      for(char a:ar) {
	    	  for(int i=0 ; i<s1.length() ;i++) {
	    		  if(a==s1.charAt(i)) {
	    			  System.out.println(a+" is common");
	    			  break;
	    		  }
	    	  }
	      }
		
	}
	
	@Test
	public void nonRepeatingChar() {
		String s="avinash";
		for(int i=0; i<s.length();i++) {
			char ch=s.charAt(i);
			if(s.indexOf(ch)==s.lastIndexOf(ch)) {
				System.out.println(ch);
				break;
			}
		}
		
	}
	
	@Test
	public void identifyVowel() {
		String s="avinash";
		
		for(int i=0; i<s.length();i++) {
			if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='o'|| s.charAt(i)=='u'||s.charAt(i)=='i' ) {
				System.out.println(s.charAt(i)+" vowel");
			}else {
				System.out.println(s.charAt(i)+" consonent");
			}
		}
		
	}
	@Test
	public void test1() {
		  String s1="login23wi8th@At,";
		  s1=s1.toLowerCase();
		  for(int i=0; i<s1.length();i++) {
				if(s1.charAt(i)>='a'&& s1.charAt(i)<='z' ) {
					System.out.println(s1.charAt(i)+" alphabet");
				}else if(s1.charAt(i)>='0'&& s1.charAt(i)<='9'){
					System.out.println(s1.charAt(i)+" integer");
				}else {
					System.out.println(s1.charAt(i)+"special char");
				}
			}
		  
	s1=s1.replaceAll("[0-9a-z]","");
		System.out.println(s1);	
		  
	}
	@Test
	public void test2() {
		String email="avi3k@gmail.com";
		String pattern="^[a-zA-Z0-9,+-.%_]+@[a-zA-Z0-9,+-._]+\\.[a-zA-Z]{2,}$";
		//"^[a-zA-Z0-9_.%+-]+@[a-zA-Z0-9_.-]+\\.[a-zA-Z]{2,}$"
		Pattern.matches(pattern, email);
		System.out.println(Pattern.matches(pattern, email));
	}
	@Test
	public void reverseWithEqualSpceing() {
		String s="avinash is a    good   boy ";
		StringBuffer word = new StringBuffer();
		StringBuffer rev = new StringBuffer();
		
		char ar[]=s.toCharArray();
//		for(int i=ar.length-1;i>=0;i--) {
//			System.out.print(s.charAt(i));
//		}
		
		for(int i=0 ; i<s.length();i++) {
			
			if(s.charAt(i)!=' ') {
				word.append(s.charAt(i));
			}else {
				rev.append(word.reverse());
				rev.append(s.charAt(i));
				word.setLength(0);
				
			}
		}
		System.out.println(rev);
		
	}
	
	@Test
	public void reverseWordAtSamePlace() {
		
		String s="avinash is a    good   boy ";
		char ar[] = s.toCharArray();
		int start=0; int end;
		for(int i=0;i<ar.length;i++) {
			if(ar[i]==' '||i==ar.length-1) {
			
				
					end=i-1;
				
				
				while(start<end) {
					char temp=ar[start];
					ar[start]=ar[end];
					ar[end]=temp;
					start++;
					end--;
					
				}
				start=i+1;
			}
			
		}
		System.out.println(Arrays.toString(ar));
		
	}
	
	
	@Test
	public void reverseWithSpceMaintained() {
		String s ="java is fun"; //output nufs ia vaj
		char ar[]= new char[s.length()];
		int index=s.length()-1;
		for(int i=0;i<s.length();i++) {
			
			if(s.charAt(i)==' ') {
				ar[i]=s.charAt(i);
			}
		}
		
		for(int i=0;i<s.length();i++) {
			
			if(s.charAt(i)!=' ') {
				
				while(ar[index]==' ') {
					index--;
				}
				
				ar[index]=s.charAt(i);
				index--;
				
				
				
			}
			
		}
		
		for(char a:ar) {
		System.out.print(a);
		}
		
	}
	@Test
	public void  completereverseString() {
		String s= "java is fun";
		char ar[] = s.toCharArray();
		int i=0;  int j = ar.length-1;
		
		
		
		while(i<j) {
//			if(ar[i]==' ') {           only this check is required to maintain original spacing [n, u, f, s,  , i, a,  , v, a, j]
//				i++;                               
//			}
//			if(ar[j]==' ') {
//				j--;
//			}
			char temp=ar[i];
			ar[i]=ar[j];
			ar[j]=temp;
			i++;
			j--;
		}
		  System.out.println(Arrays.toString(ar));
	}
	
	@Test
	public void funIsjava() {
		
		//combined approach needed
		String s= "java is fun";
		char ar[] = s.toCharArray();
		int i=0;  int j = ar.length-1;
		
	//reverse position of each char
		while(i<j) {

			char temp=ar[i];
			ar[i]=ar[j];
			ar[j]=temp;
			i++;
			j--;
		}
		
		// reverse at same position
		int start=0; int end;
		for(int k=0;k<ar.length;k++) {
			if(ar[k]==' '||k==ar.length-1) {
			
				
					end=k-1;
				
				
				while(start<end) {
					char temp=ar[start];
					ar[start]=ar[end];
					ar[end]=temp;
					start++;
					end--;
					
				}
				start=k+1;
			}
			
		}
		
		  System.out.println(Arrays.toString(ar));
	}
	
	@Test
	public void vowel() {
		String s = "To The New";
		char ar[]=	s.toCharArray();
		char yowel[] = {'a','e','i','o','u'};
		s=s.toLowerCase();
		for( char bo:yowel) {
			for(char a:ar) {
				if(a==bo) {
					System.out.println(a);
				}
			}
			
		}
		
	
		
		
	}
  
}
