package AddPlaceAPI;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class SumValidation {
	@Test
	public void getCoursePrice() {
		int sum=0;
		JsonPath js = new JsonPath(Payload.CoursePrice());
		int count=js.getInt("courses.size()");
		for (int i = 0; i < count; i++) {
			int courseprice = js.get("courses[" + i + "].price");
			int courseCopies=js.get("courses[" + i + "].copies");
			int individualcousefee=courseprice*courseCopies;
			System.out.println("total amount "+individualcousefee);
			sum=sum+individualcousefee;
			System.out.println("Total purchase amount "+sum);
			
		}
		Assert.assertEquals(sum, 910);
		
	}

}
