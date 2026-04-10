package jsonObject;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class Pojoclass {

	String phone_no ;
	
	String name ;
	
	String location ;
	
	String  courses[] ;
//	List c;

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getPhone_no() {
		return phone_no;
	}

	public void setPhone_no(String phone_no) {
		this.phone_no = phone_no;
	}

	public String[] getCourses() {
		return courses;
	}

	public void setCourses(String[] courses) {
		this.courses = courses;
	}
	
//	public void setcc(List c) {
//		this.c=c;
//	}

	
   
	
}
