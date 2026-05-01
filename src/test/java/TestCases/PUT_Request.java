package TestCases;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class PUT_Request {
	@Test
	public void Put_resuest () {
		
		RestAssured.baseURI = "https://restful-booker.herokuapp.com/booking/";
		
		String payload = "{\"firstname\":\"Aravind\",\"lastname\":\"Tester\"}";	
		given().header("Content-Type","application/json").
		body(payload).
		when().patch("/89").
		then().statusCode(200).log().all();
		
	}

}
