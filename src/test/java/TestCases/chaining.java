package TestCases;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

public class chaining {
	String id;
	String Token;
	@Test(priority =1)
	public void token () {
		
		//RestAssured.baseURI = "https://restful-booker.herokuapp.com/";
		
		String payload = "{\"username\":\"admin\",\"password\":\"password123\"}";		
		
		Response  respone = given().baseUri("https://restful-booker.herokuapp.com/").header("Content-Type","application/json").body(payload).
		when().post("/auth");
		
		respone.then().statusCode(200).log().all();
		
		 Token = respone.jsonPath().getString("token");
		
		System.out.println(Token);
		
		
	}
	@Test(priority =2)
	public void createnewid () {
		 
		String payload = "{\n" +
			    "  \"firstname\": \"Jim\",\n" +
			    "  \"lastname\": \"Brown\",\n" +
			    "  \"totalprice\": 111,\n" +
			    "  \"depositpaid\": true,\n" +
			    "  \"bookingdates\": {\n" +
			    "    \"checkin\": \"2024-01-01\",\n" +
			    "    \"checkout\": \"2024-12-31\"\n" +
			    "  },\n" +
			    "  \"additionalneeds\": \"Breakfast\"\n" +
			    "}";
		
		Response response = given().baseUri("https://restful-booker.herokuapp.com").header("Content-Type","application/json")
				.body(payload).
		when().post("/booking");
		
		response.then().statusCode(200).log().all();
		id = response.jsonPath().getString("bookingid");
		
		System.out.println(id);
	}
	
	@Test(priority =3)
	public void updatedata() {
		
		
String payload = "{\"firstname\":\"aravind\",\"lastname\":\"Tester\"}";		
		
		Response  respone = given().baseUri("https://restful-booker.herokuapp.com").header("Content-Type","application/json").
				header("Accept","application/json").header("cookie","token="+Token).body(payload).
		when().patch("/booking/"+id);
		
		respone.then().statusCode(200).log().all();
		
		String name = respone.jsonPath().getString("firstname");
		String lastname = respone.jsonPath().getString("lastname");
		
		
		
		System.out.println(name);
		System.out.println(lastname);
		
		Assert.assertEquals(name,"aravind","name not found");
		
		Assert.assertEquals(lastname,"Tester","lastname not found");
		
	}
	

}
