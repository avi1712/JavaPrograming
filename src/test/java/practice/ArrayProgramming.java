package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.testng.annotations.Test;

public class ArrayProgramming {
	
	
	@Test
    public  void removeElemntfromArray() {
        System.out.println("Try programiz.pro");
String [] ar = {"avinash", "mohan","ram","kanhaiya","shankar","shankara"};
//   List<String> list = Arrays.asList(ar); //non mutable list          learning 1
//   System.out.println(list);
  
  List<String> list = new ArrayList<>(Arrays.asList(ar));//mutable       learning 2
  
  list.remove(0);
  list.remove("ram");
    System.out.println(list);
  
  String arr[]= list.toArray(new String[0]);                          //   learning 3
  
  System.out.println(Arrays.toString(arr));                           // learning  4
  
    }
	
	
	
	
	@Test
public void sortInAcendingOrder() {
		
		int arr[] = { 20,30,40,15,10, 13,5,100};
			
	for(int i=0 ; i<arr.length;i++) {
		
		for(int j=i+1 ; j<arr.length;j++) {
			if(arr[i]>arr[j]) {
				int n=arr[i];
				arr[i]=arr[j];
				arr[j]=n;
			}
		}
	}
	for(int i=0; i< arr.length;i++) {
		System.out.println(arr[i]);
	}
	}
	
	
	
	@Test
	public void sortDecendingOrder() {
		int arr[] = { 20,30,40,15,10, 13,5,100};
		
		for(int i=0 ; i<arr.length;i++) {
		 
			for(int j=i+1; j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					int n=arr[i];
					arr[i]=arr[j];
					arr[j]=n;
				}
			}
		}
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}		
		
	}
	@Test
	public void sortingUsingWrapper() {
		  Integer arr[] = {20, 30, 40, 15, 10, 13, 5, 100}; // Note: use Integer (not int)

		    Arrays.sort(arr, Collections.reverseOrder());

		    for (int i = 0; i < arr.length; i++) {
		        System.out.println(arr[i]);
		    }
	}
	
	@Test
	public void secondlargestNo() {
		int arr[] = { 20,30,40,15,10, 13,5,100,97};
        for(int i=0 ; i<arr.length;i++){
            
            for(int j=i+1 ; j<arr.length; j++){
                if(arr[i]<arr[j]){
                    int n=arr[i];
                    arr[i]=arr[j];
                    arr[j]=n;
                    
                }
            }
            
        }
        System.out.println(arr[1]+" second largest no");
	}
	@Test
	public void validateTwoArraysAreEqual() {
		int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {1, 2, 3, 4};
        boolean isEqual = true;
        if (arr1.length != arr2.length) {
            isEqual = false;
        } else {
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i]) {
                    isEqual = false;
                    break;
                }
            }
        }

        System.out.println(isEqual ? "Arrays are equal." : "Arrays are not equal.");
        
      if( Arrays.equals(arr1, arr2)) {
    	  System.out.println("both Arrays are equal.");
      }
	}
	@Test
	public void  mergeTwoString() {
		   System.out.println("Try programiz.pro");
		      int[] arr1 = {1, 2, 3};
		        int[] arr2 = {4, 5, 6};
		        
		        int [] arrmerged=new int [arr1.length+arr2.length];
		        for(int i=0;i<arr1.length;i++){
		            arrmerged[i]=arr1[i];
		        }
		         for(int i=0;i<arr2.length;i++){
		            arrmerged[(arr1.length)+i]=arr2[i];
		        }
		        System.out.println(Arrays.toString(arrmerged));
	}
	
	@Test
	public void splitArrays() {
		  int[] arr = {1, 2, 3, 4, 5, 6};
	      int [] ar1 = new int[arr.length/2];
	      int [] ar2 = new int[arr.length/2];
	      
	   for(int i=0 ; i< arr.length/2;i++){
	      
	           ar1[i]=arr[i];
	      
	      
	   }
	    for(int i=0 ; i< arr.length/2;i++){
	       
	           ar2[i]=arr[arr.length/2+i];
	     
	      
	   }
	   System.out.println(Arrays.toString(ar1)+"   "+Arrays.toString(ar2));
	     
	}
	
	@Test
	public void shiftzerotolast() {
		int[] arr = {0, 2, 0, 4, 0, 6}; // output {2,4,6,0,0,0}
		
		for(int i=0;i<arr.length;i++) {
			
			for(int j=i+1; j<arr.length;j++) {
				
				if(arr[i]==0) {
					arr[i]=arr[j];
					arr[j]=0;
							
				}}			
			
		}
		
		for(int i=0 ; i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}
	
	@Test
	public void findMissingNo() {
		int nar[]= {1,2,4,5,} ; // sum=n(n+1)/2
		
	int 	n=5; 
		int sum = n*(n+1)/2;
		
		System.out.println(sum);
		int msum = 0;
		for(int i=0 ; i<nar.length;i++) {
			msum=msum+nar[i];
		}
		
		int missingNo=sum-msum;
		System.out.println(missingNo);
		
	}
	
	@Test
	public void findCommonElementsInArray() {
		 int[] arr1 = {1, 2, 3,5,6};
	      int[] arr2 = {4, 5, 6};
	      
	   int l;
	   
	   if(arr1.length>arr2.length) {
		   l=arr1.length;
	   }else {
		   l=arr2.length;
	   }
	      
	   System.out.println(l);
	     for(int i=0 ; i<l;i++) {
	    	 
	    	 for(int ar:arr2) {
	    		 if(arr1[i]==ar) {
	    			 System.out.println(arr1[i]+"   common element");
	    			break;
	    		 }
	    	 }
	     }
	      
	}
	
	

        @Test
	    public  void leftRotation() {
	    	int[] ar = {1, 2, 3, 4, 5};
			//expected- 3,4,5,1,2
		 int   n = 2 ;
		    int j;
		    for(int i=0 ; i<2;i++){
		       int first=ar[0]; 
		        for(j=0;j<ar.length-1;j++){
		            ar[j]=ar[j+1];
		        }
		        ar[j]=first;
		    }
			for(int i=0 ; i<ar.length;i++){
			    System.out.print(ar[i]);
			}
	    }
        
        @Test
        public void rightRotation() {
            int[] ar = {1, 2, 3, 4, 5}; // Original array
            int n = 2; // Number of right rotations

            for (int i = 0; i < n; i++) {
                int last = ar[ar.length - 1]; // Save the last element
                for (int j = ar.length - 1; j > 0; j--) {
                    ar[j] = ar[j - 1]; // Shift elements to the right
                }
                ar[0] = last; // Put the last element at the front
            }

            // Print the rotated array
            for (int i = 0; i < ar.length; i++) {
                System.out.print(ar[i] + " ");
            }
        }
        
        
        @Test
        public  void longestString() {
            System.out.println("Try programiz.pro");
    String [] ar = {"avinash", "mohan","ram","kanhaiya","shankar","shankara"};
            String max=ar[0];
            for(int i=0;i<ar.length;i++){
                if(ar[i].length()>max.length()){
                    max=ar[i];
                }
            }
          //  System.out.println(max);
            
            for(int i=0;i<ar.length;i++){
                if(ar[i].length()==max.length()){
                    System.out.println(ar[i]);
                }
            }
        
        }
        
        @Test
        public void shortestString() {
        	
        String [] ar = {"avinash", "mohan","ram","kanhaiya","shankar","shankara"};
        
        String shortest=ar[0];
        
        for(int i=0;i<ar.length;i++) {
        	if(ar[i].length()<ar[0].length()){
        		shortest=ar[i];
        	}
        }
        System.out.println(shortest);
        
        }
        
        
        
        
        
        @Test
        public void removeElementfromArray() {
        	String [] ar = {"avinash", "mohan","ram","kanhaiya","shankar","shankara"};
        	 List<String> lst = Arrays.asList(ar);
        	ArrayList<String> list = new ArrayList<String>(lst);
  //      	list.add("rama")  ;
//        	list.add("sita");
//        	list.add("jaiho");
        //	list.addAll(lst);
        	list.remove("avinash");
        	
        	
        Object[] ar1=list.toArray();
       
        
        for(Object arr:ar1) {
        	System.out.println(arr);
        }
        	
        
        }
        
        
        
        
        
        
	
	
/*	Count the number of occurrences of each element in an array.

	How to search for an element in an array using binary search?

	Write a Java method to rotate an array (left or right) by n positions.

	How to remove a specific element from an array? 
	
	Find the length of the longest string in the array.*/
	
//some other Questions on Array

   @Test
   public void checkarrayissorted() {
	   int[] arr = {10, 20, 50, 40,45};
	   
	   boolean status=true;
	   for(int i=0 ; i<arr.length;i++) {
		   
		   for(int j=i+1;j<arr.length;j++) {
			   
			   if(arr[i]>arr[j]) {
				   status=false;
				   
				   break;
			   }}     
		   
	   }
	   String result = (status==false ? "not in asc" :"array is already ordered");
	    System.out.println(result)   ;
}
   @Test
   public void findmissingNoInArray() {
	   int[] arr = {10, 20, 30, 40,45,60 ,75,80};// in case of sum of first natural no=n(n+1)/2
	   
	 int missing=0;
	 int diff=10;
	 int expected= arr[0];
	 for(int i=0 ; i<arr.length;i++) {
		 if(arr[i]!=expected) {
			 missing=expected;
		 }
		 expected=expected+diff;
		 System.out.println("Missing number: " + missing);
	 }

	        System.out.println("Missing number: " + missing);
	    }
   
   
   @Test
   public void removeDuplicatesFromArray() {
	   int[] ar = {10, 20, 30, 40,40,60 ,75,50,50};
	   LinkedHashSet set = new LinkedHashSet();
	   
   for(int a:ar) {
	   set.add(a);
   }
      Object[] intar = set.toArray(new Integer[0]);
     
      System.out.println("Missing number: " + Arrays.toString(intar));
   }
   
   
   
   @Test
   public void mergeTwoArray() {
	   int ar []= {10,20,30,40,50};
	   int ar1[] = {10,20,30,67};
	   int size= ar.length+ar1.length;
	   int ar2[]=new int[size];
	   int index=0;
	   for(int i=0;i<ar.length;i++) {
		   ar2[i]=ar[i];
		   index++;
	   }
	   for(int i=0;i<ar1.length;i++) {
		   ar2[index]=ar1[i];
		   index++;
	   }
	   System.out.println(Arrays.toString(ar2));
	   
   }
   
   @Test
   public void duplicateCharacter() {
	   String s = "avinash kumar is my name";
	   LinkedHashSet<Character> set = new LinkedHashSet();
	   
	   for(int i=0;i<s.length();i++) {
		   set.add(s.charAt(i));
	   }
	   
	   for(char c:set) {
		   
		   int count=0;
		   
		   for(int i=0;i<s.length();i++) {
			   if(c==s.charAt(i)) {
				   count++;
			   }
		   }
		   if(count>1) {
			   System.out.println("duplicate  "+c+"  --   count   "+count);
		   }
		   
	   }
   }
   
   @Test
   public void shortString() {
	   String [] ar = {"avinash", "mohan","ram","kanhaiya","shankar","shankara"};
	   
	   
	   for(int i=0;i<ar.length;i++) {
		  
		   
		   
		   for(int j=i+1;j<ar.length;j++) {
			   
			   if(ar[i].length()>ar[j].length()) {
				   String tmep=ar[i];
				   ar[i]=ar[j];
				   ar[j]=tmep;
				   
			   }
		   }
	   }
	   
	   System.out.println(Arrays.toString(ar));
   }
   
   @Test
   public void practice() {
	   int ar[] = {1,2,6,8,3,6,7};
	   for(int i=0;i<3;i++) {
		  int last = ar[ar.length-1] ; 
		  int j;
		   for(j=ar.length-1;j>0;j--) {
			   ar[j]=ar[j-1];
		   }
		   ar[j]=last;
	   }
	   System.out.println(Arrays.toString(ar));
   }
   
   @Test
   public void split() {
	   int ar []= {10,20,30,40,50,60};
	   int ar1[] =new int[ar.length/2];
	   int ar2[]=new int [ar.length/2];
	   for(int i=0;i<ar.length/2;i++) {
		   ar1[i]=ar[i]; 
	   }
	   for(int i=0;i<ar.length/2;i++) {
		   ar2[i]=ar[ar.length/2+i]; 
	   }
	   System.out.println(Arrays.toString(ar1));
	   System.out.println(Arrays.toString(ar2));
   }
  
   @Test
   public void commonElement() {
	   int ar []= {10,20,30,40,50,60};
	   int ar1[] = {10,1,2,3,50};
	   
	   for( int a:ar1) {
		   
		   for(int i=0;i<ar.length;i++) {
			   if(a==ar[i]) {
				   System.out.println(a);
				   break;
			   }
		   }
	   }
	   
   }
   
   @Test
   public void removeElementFromArray() {
	   int ar []= {10,20,30,40,50,60};
	
	   LinkedList<Integer> set = new LinkedList();
	
	   for(int s:ar){
		   set.add(s);
	   }
	  set.remove(1);
	 Integer ar1[]= set.toArray(new Integer[0]);
	 System.out.println(Arrays.toString(ar1));
	   
   }
   
   @Test
   public void arrayequal() {
	   
	   int[] arr1 = {1, 2, 3, 4};
       int[] arr2 = {1, 2, 3, 4};
       if(arr1.length==arr2.length) {
    	   Arrays.sort(arr1);
    	   Arrays.sort(arr2);
       }else {
    	   System.out.println("not equal");
    	   return;
       }
       if(Arrays.equals(arr1, arr2)) {
    	   System.out.println("Anagram");
       }
       
   }
   
   @Test
   public void splitArray() {
	   
	   int[] arr1 = {1, 2, 3};
       int[] arr2 = {4, 5, 6};
       int[] arr = new int [arr1.length+arr2.length];
	   int index=0;
	   for(int i=0;i<arr1.length;i++) {
		  
		  arr[i]=arr1[i];
		  index++;
	   }
	   for(int i=0;i<arr2.length;i++) {
		   arr[index+i]=arr2[i];
	   }
	 
	  System.out.print(Arrays.toString(arr)+" ar2");
	   
   }
   
   @Test
   public void tests() {
	   String [] ar = {"avinash", "mohan","ram","kanhaiya","shankar","shankara"," ","",null};  
	   LinkedHashSet<String> set = new LinkedHashSet();
	  
	   for(int i=0;i<ar.length;i++) {
		   if(ar[i]!=null&&!ar[i].isBlank()) {
		   set.add(ar[i]);
	   }  
	   
   }
	   String[] set3= set.toArray(new String[0]);
	
	   System.out.println(Arrays.toString(set3));
   }
   
   @Test
   public void practice1(){
	   int[] arr1 = {1, 2, 3};
       int[] arr2 = {4, 5, 6};
       int index=0;
       int arr [] = new int [arr1.length+arr2.length];
       
       for(int i=0;i<arr1.length;i++) {
    	   arr[i]=arr1[i];
    	   index++;
       }
       for(int i=0;i<arr2.length;i++) {
    	   arr[index]=arr1[i];
    	   index++;
       }
	   System.out.println(Arrays.toString(arr));
   }
   
   @Test
   public void tests1() {
	   
	   Scanner scan = new Scanner(System.in);
	         int n =scan.nextInt();
	         
	         n=123;
	         int max=0;
	         while(n>0) {
	        	 int r = n%10;
	        	 if(r>max) {
	        		 max=r;
	        	 }
	        	 
	        	 n=n/10;
	         }
	         
	         System.out.println(max);
	         
	   
	   
   }
}

   
   
   
   
   
   
