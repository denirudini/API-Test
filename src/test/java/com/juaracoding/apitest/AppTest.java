package com.juaracoding.apitest;

import org.hamcrest.CoreMatchers;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

/**
 * Unit test for simple App.
 */
public class AppTest {
    RequestSpecification requestSpecification = RestAssured.given();        
    Response response ;
    ValidatableResponse validatableResponse;
    // final String BASE_URL = "https://688b48362a52cabb9f51020e.mockapi.io";
    final String BASE_URL = "http://127.0.0.1:8000";
     String id;
   
    // @Test()
    // public void tc001() {
    // // Set the base URI for RestAssured
    //     RestAssured.baseURI = BASE_URL;
        
    //     // Send a GET request to the specified endpoint
    //     requestSpecification = RestAssured.given();

    //     // Set the base path for the request
    //     response = requestSpecification.get("/Products");
    //     // response.prettyPrint();

    //     // Validate the response
    //     validatableResponse = response.then();

    //     // Check if the response is successful
    //     int actualStatusCode = response.getStatusCode();
    //     int expectedStatusCode = 200;
    //     validatableResponse.statusCode(200);
    //     Assert.assertEquals(actualStatusCode, expectedStatusCode, "Status code is not 200");

    //     // Check if the response contains a specific header
    //     String actualStatusLine = response.getStatusLine();
    //     String expectedStatusLine = "HTTP/1.1 200 OK";
    //     Assert.assertEquals(actualStatusLine, expectedStatusLine);

    // }
    // @Test()
    // public void tc002() {
    //     RestAssured.baseURI = BASE_URL;
    //     RestAssured.given()
    //         .when()
    //         .get("/Products/2")
    //         .then()
    //         .statusCode(200)
    //         .statusLine("HTTP/1.1 200 OK")
    //         .body("title", CoreMatchers.equalTo("hahah nyobaan"))
    //         .body("price", CoreMatchers.equalTo("787.65"));

    // }

    @Test()
    public void tc0003() {
        RestAssured.baseURI = BASE_URL;
        // Buat request spec
        requestSpecification = RestAssured.given();

        requestSpecification.header("Authorization", "Token cacfc0d749cea7f1b872284fed7c6480caa4e893");

        response = requestSpecification.get("/catalogs/groups/");

        response.prettyPrint();

        validatableResponse = response.then();

        int actualStatusCode = response.getStatusCode();
        int expectedStatusCode = 200;
        Assert.assertEquals(actualStatusCode, expectedStatusCode);

        String actualStatusLine = response.getStatusLine();
        String expectedStatusLine = "HTTP/1.1 200 OK";
        Assert.assertEquals(actualStatusLine, expectedStatusLine);
    }

    // post add data
     @Test()
    public void tc0004() {
        JSONObject payload = new JSONObject();

        payload.put("title", "Tempe");
        payload.put("origin", "Makan Gratis");

        // response.prettyPrint();

        requestSpecification.header("Content-Type", "application/json");
        requestSpecification.body(payload.toString());

        response = requestSpecification.post("/catalogs/groups/");

        String jsonString = response.asString();
        id = JsonPath.read(jsonString, "$.id").toString();

        System.out.println("SELESAI DIBUAT");

    }
  

    @Test(enabled = true)
    public void tc0005() {
        response = requestSpecification.get("/catalogs/groups/" + id + "/");

        response.prettyPrint();

        validatableResponse = response.then();

        int actualStatusCode = response.getStatusCode();
        int expectedStatusCode = 200;
        Assert.assertEquals(actualStatusCode, expectedStatusCode);

        String actualStatusLine = response.getStatusLine();
        String expectedStatusLine = "HTTP/1.1 200 OK";
        Assert.assertEquals(actualStatusLine, expectedStatusLine);

        System.out.println("SELESAI DIGET DETAIL");
    }

    @Test()
    public void tc0006() throws InterruptedException {
        Thread.sleep(15000);

        JSONObject payload = new JSONObject();

        payload.put("title", "Tahu");
        payload.put("origin", "Makan Gratis Tapi Kok Aneh");

        requestSpecification.header("Content-Type", "application/json");
        requestSpecification.body(payload.toString());

        response = requestSpecification.put("/catalogs/groups/" + id + "/");

        System.out.println("SELESAI DIUPDATE");

    }

    @Test()
    public void tc0007() throws InterruptedException {
        Thread.sleep(15000);
        response = requestSpecification.delete("/catalogs/groups/" + id + "/");
        System.out.println("SELESAI DIHAPUS");

    }
}

