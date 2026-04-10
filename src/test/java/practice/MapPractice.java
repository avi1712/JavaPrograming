package practice;
import java.util.*;
import java.util.Map.*;

import org.testng.annotations.Test;
public class MapPractice {
	
	@Test
	public void hashmapPractice() {
		
		HashMap<Integer,String>  hm = new HashMap<Integer,String>();
		
		hm.put(1,"rama");
		hm.put(4, "srisita");
		hm.put(2, "shyama");
		hm.put(3, "shriRadha");
		
	Set<Integer> sett=	hm.keySet();
	Collection<String> intt = hm.values();
		
//		for(int k:sett) {
//			
//			System.out.print(k+"  ");
//			System.out.print(hm.get(k));
//			
//			System.out.println();
//		}
		
//		for( String c:intt) {
//			System.out.println(c);
//		}
		
		Set<Entry<Integer, String>> ent = hm.entrySet();
		
	
//		
//		for(Entry<Integer, String> ss:ent) {
//			System.out.println(ss.getValue());
//			System.out.println(ss.getKey());
//		}
		String s1 = "ram";
		String s2= "Ram";
		System.out.println("check  "+s1==s2);
	

}
}
