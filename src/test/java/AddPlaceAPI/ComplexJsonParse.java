package AddPlaceAPI;

import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
	JsonPath js=new JsonPath(Payload.CoursePrice());	
    int courses=js.getInt("courses.size()");
    System.out.println("No of courses is "+courses);
    
    //Print purchase amount
	}

}
