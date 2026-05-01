package TestCases;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class GET_Request {
	@Test
	public void get_resuest () {
		
		RestAssured.baseURI = "https://restful-booker.herokuapp.com";
		
		
		given().
		when().get("/booking").
		then().statusCode(200).log().all();
		
	}

}
