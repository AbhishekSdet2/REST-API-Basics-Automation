package AddPlaceAPI;

import static org.testng.Assert.assertListNotContainsObject;

import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
		JsonPath js = new JsonPath(Payload.CoursePrice());
		int courses = js.getInt("courses.size()");
		System.out.println("No of courses is " + courses);

		// Print purchase amount
		int purchaseAmount = js.getInt("dashboard.purchaseAmount");
		System.out.println("Purchase amount " + purchaseAmount);

		// Find the title of my first course
		String firstCourse = js.getString("courses[0].title");
		System.out.println(firstCourse);

		// Get all course name from json
		System.out.println("*****All courses*****");
		for (int i = 0; i < courses; i++) {
			String courseTitle = js.get("courses[" + i + "].title");
			String courseprice = js.get("courses[" + i + "].price").toString();
			System.out.println(courseTitle);
			System.out.println(courseprice);
		}

		System.out.println("Print copies sold by Cypress");
		int copiesSold = 0;
		for (int i = 0; i < courses; i++) {
			String courseTitle = js.get("courses[" + i + "].title");
			if (courseTitle.equalsIgnoreCase("Cypress")) {
				copiesSold = js.getInt("courses[" + i + "].copies");
				System.out.println(copiesSold);
				break;
			}
			

		}
		
		
		
	}

}
