package AddPlaceAPI;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

public class RestAPIProject {

	public static void main(String[] args) {
		// Validate if Add Place API is working as expected or not
		// given- all input details
		// when- submit the API
		// Then- validate the response

		RestAssured.baseURI = "https://rahulshettyacademy.com/";
		String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
				.body("{\r\n" + "  \"location\": {\r\n" + "    \"lat\": -38.383494,\r\n" + "    \"lng\": 33.427362\r\n"
						+ "  },\r\n" + "  \"accuracy\": 50,\r\n" + "  \"name\": \"Frontline house\",\r\n"
						+ "  \"phone_number\": \"(+91) 983 893 3937\",\r\n"
						+ "  \"address\": \"29, side layout, cohen 09\",\r\n" + "  \"types\": [\r\n"
						+ "    \"shoe park\",\r\n" + "    \"shop\"\r\n" + "  ],\r\n"
						+ "  \"website\": \"http://google.com\",\r\n" + "  \"language\": \"French-IN\"\r\n" + "}")
				.when().post("maps/api/place/add/json").then().log().all().assertThat().statusCode(200)
				.body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)").extract().response()
				.asString();

		System.out.println(response);
		JsonPath path = new JsonPath(response);
		String place_id = path.getString("place_id");
		System.out.println("id is " + place_id);

		// update place api
		String addressvalue="krishna mohan residency,hormavu";
		given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
				.body("{\n" + "  \"place_id\": \"" + place_id + "\",\n" + "  \"address\": \"" + addressvalue + "\",\n" 
						+ "  \"key\": \"qaclick123\"\n" + "}")
				.when().put("maps/api/place/update/json").then().log().all().assertThat().log().all().statusCode(200)
				.body("msg", equalTo("Address successfully updated"));

		// Get Place API
		String getresponse = given().log().all().queryParam("key", "qaclick123").queryParam("place_id", place_id)
				.header("Content-Type", "application/json").when().get("maps/api/place/get/json").then().log().all()
				.assertThat().log().all().statusCode(200).header("Server", "Apache/2.4.52 (Ubuntu)").extract()
				.response().asString();

		System.out.println("Get Response" + getresponse);
		JsonPath resPath = new JsonPath(getresponse);
        String actualAddress=resPath.getString("address");
        System.out.println(actualAddress);
        Assert.assertEquals(actualAddress,addressvalue );
        		
        		
		
	}

}
