package practice;

import java.util.Scanner;

import org.testng.annotations.Test;

public class NumberProgramming {
	int nk=1;
	int a=1;
	@Test
	public void largestDigitInNumber() {
		

		System.out.println("enter any no");
		Scanner s= new Scanner(System.in);
		int n=s.nextInt();
		int large=0;
		while(n!=0)
		{
			int r=n%10;
			if(r>large)
			{
				large=r;
			}
			n=n/10;
			
		}
		System.out.println(large);
		
	}
	
	@Test
	public void indiaInPattern() {
		
		String s="INDIA";
		
		for(int j=1 ; j<=s.length();j++) {
			
		for(int i=0;i<j;i++) {
			
			System.out.print(s.charAt(i));
		}
		
		System.out.println("");
		
		}
		
	}
	
	@Test
	public void pyramidstarPattern() {
		int rows = 5;
        for(int i = 1; i <= rows; i++) {
            for(int j = i; j < rows; j++) {
                System.out.print("12");   ///PRINT SPACE 
            }
            for(int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("* ");           //PRINT STAR
            }
            System.out.println();
        }
	}
	/*
	
	* * * * *   
	* * * *     
	* * *       
	* *         
	* 
*/
	@Test
	 public  void inverted_half_pyramid() {
	        System.out.println("Try programiz.pro");
	        int row=5;
	        for(int i=1;i<=row;i++){
	            
	            for(int k=i;k<=row;k++){
	                System.out.print("* ");
	            }
	            for(int j=1;j<=i;j++){
	                System.out.print("  ");
	            }
	            System.out.println();
	        }
	    }
	/*
         * 
       * * 
     * * * 
   * * * * 
 * * * * * 
 
 */
	
	@Test
	public  void half_pyramid() {
        System.out.println("Try programiz.pro");
        int row=5;
        for(int i=1;i<=row;i++){
            for(int j=i;j<=row;j++){
                System.out.print("  ");
            }
            for(int k=1;k<=i;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
	@Test
	public void sumOfnNaturalno() {
		
		//formula sum= n*(n+1)/2
		int n=10;
		int sum=10*(10+1)/2;
		System.out.println(sum);	
		int sum1=0;
		int sum2=0;
		for(int i=0;i<=10;i++) {
			sum1=sum1+i;
		}
		
		System.out.println(sum1);
		
		//sum of first n even/odd no formula sum=sum+2*i
		
		for(int i=1;i<=5;i++) {
			//sum2=sum2+2*i;       // even
			sum2=sum2+2*i-1;       //odd
		}
		System.out.print(sum2);
		
		
	}
	@Test
	public void sumfon() {             //Recursion without loop performing the action
		
	System.out.println(nk);
	
	  nk++;
	  if(nk>10) {
		  return;
	  }
	  sumfon();
	}
	@Test
 public void swaping() {
	 int a=10;
	 int b=20;
	// int c=a+b;
	// a=b;
	// b=c-a;
	 b=(a+b)-b;
	 a=a+b;
	 System.out.println(a+"  a");
	 System.out.println(b+"  b");
 }
	@Test
	public void pallindrome() {
		int n=323;
		int sum=0;
		int temp=n;
		while(n>0) {
			int r= n%10;
			
			sum=sum*10+r;
			n=n/10;
		}
		if(sum==temp) {
			System.out.println("pallandrome");
		}else {
			System.out.println("not pallandrome");
		}
		
	}
	@Test
	public void larg() {
		int n= 5698;
		int large=0;
		while(n>0) {
			int r=n%10;
			if(r>large) {
				large=r;
			}
			n=n/10;
		}
		System.out.println(large);
	}
	
	@Test
	public void leapYear() {
		
		Scanner s = new Scanner(System.in);
	System.out.println("Enter year ");
		
		int year=s.nextInt();
		
		if((year%400==0 )|| ((year%4==0) && (year%100 !=0))) {
			
		 System.out.println(year + " is a leap year");
		 
			
		}else {
			System.out.println("not a leap year");
		}
		
	}
	
	@Test
	public void hcf_LCM() {
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number for LCM andHCF");
		
		int n=s.nextInt();
		
		System.out.println("Enter another number for LCM andHCF");
		int m=s.nextInt();
		
		int a=n;
		int b=m;
		
		while(b!=0) {
			int temp= b;
			b=a%b;
			a=temp;
			
			
			
		}
		System.out.println(a+" ---");
		
		int lcm = (n*m)/a; //(n*m)/hcf
		System.out.println(lcm+"==");
		
	}
	
	@Test
	public void perfectNumber() {
		
		int n=28;// 1, 2 , 4,7,14
		int sum=0;
		for(int i=1 ; i<n;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
		}
		if(sum==n) {
			System.out.println(n + "is perfect no");
		}
	}
	
	@Test
	public void armstrongNumber() {
		int n =153 ;  //1^3+5^3+3^3=153
		int temp=n;
		double sum=0;
		while(n>0) {
		  int r= n%10;
		  System.out.println(r);
		//  sum=sum+Math.pow(r, 3);
		  sum=sum+(r*r*r);
		  n=n/10;
		}
		if(sum==temp) {
			System.out.println("armstrong  number");
		}else {
			System.out.println("not armstrong number");
		}
	}
	
	@Test
	public void primeNumbers() {
		Scanner s = new Scanner(System.in);
		System.out.println("enter first number");
		int n=s.nextInt();
		System.out.println("enter second number");
		int m=s.nextInt();
		
		prime(n);
		prime(m);
	}
	
	public void prime(int n) {
		
		int count=0;
		
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				count++;
			}
			
			
		}
		if(count==0) {
			System.out.println(n+"  is  prime");
		}else {
			System.out.println(n +" is composite number");
		}
		
	}
	@Test
	public void factorial() {
		int n=4;
		int sum=1;
		for(int i=1 ; i<=n;i++) {
			sum=sum*i;
		}
		System.out.println(sum);
		
	}
	@Test
	public void pyramid() {
		int n=5;
		char c='A'; char last = 'E';
		for(int i=1 ; i<=(last-c)+1;i++) {
			
              
			
			for(int j=1;j<=i;j++) {
				
				System.out.print(c+" ");
			}
			++c;
			
			System.out.println();
			
		}
	}
	
	@Test
	public void fibonaci() {
		int a=1;
		int b=2;
		int c=2;
		System.out.print(a+" ");
		System.out.print(b+" ");
		int count=0;
		while(c<100) {
			
			 c=a+b;
		
			count++;
		//	System.out.println(count+"  count");
			if(count==10 ) {
				return;
			}
			System.out.print(c+ " ");
			a=b;
			b=c;
		}
		
	}
	@Test
	public void prime100() {
		for(int n=1;n<=100;n++) {
			int count=0;
			for(int i=2;i<n;i++) {
				
				if(n%i==0) {
					count++;
				}
			}
			if(count==0) {
				System.out.println("prime no."+" "+n);
			}
			
		}
	}
 
}

