package Comprehensiveassignment.Comprehensiveassignment;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Restassured {

    @Test
    public void positiveTest_validCapital() {
        Response response = RestAssured
                .given()
                .when()
                .get("https://restcountries.com/v3.1/capital/tallinn");

        System.out.println("Response: " + response.asString());

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void negativeTest_invalidCapital() {
        Response response = RestAssured
                .given()
                .when()
                .get("https://restcountries.com/v3.1/capital/fcapital");

        System.out.println("Response: " + response.asString());

        Assert.assertEquals(response.getStatusCode(), 404);
    }
}
