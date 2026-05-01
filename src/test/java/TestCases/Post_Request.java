package TestCases;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class Post_Request {
	
	String Token;
	@Test
	public void post_resuest () {
		
		//RestAssured.baseURI = "https://restful-booker.herokuapp.com/";
		
		String payload = "{\"username\":\"admin\",\"password\":\"password123\"}";		
		
		Response  respone = given().baseUri("https://restful-booker.herokuapp.com/").header("Content-Type","application/json").body(payload).
		when().post("/auth");
		
		respone.then().statusCode(200).log().all();
		
		 Token = respone.jsonPath().getString("token");
		
		System.out.println(Token);
		
		
	}

}
