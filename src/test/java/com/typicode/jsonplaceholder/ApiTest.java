package com.typicode.jsonplaceholder;

import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class ApiTest {
    @Test
    public void testGet() {
        ApiService apiService = new ApiService();
        apiService.doGetRequest();
        Assertions.assertEquals(200, apiService.getStatusCode());
    }

    @Test
    public void testGet2() {
        Response response = given().when().get("https://jsonplaceholder.typicode.com/posts/1");
        response.then().log().all().statusCode(200);
    }

    @Test
    public void testPost() {
        String BODY = """
                {
                    "userId": 1,
                    "id": 3,
                    "title": "ea molestias quasi exercitationem repellat qui ipsa sit aut",
                    "body": "et iusto sed quo iure\\nvoluptatem occaecati omnis eligendi aut ad\\nvoluptatem doloribus vel accusantium quis pariatur\\nmolestiae porro eius odio et labore et velit aut"
                }
                """;
        Response response = given().body(BODY).when().post("https://jsonplaceholder.typicode.com/posts");
        response.then().log().all().statusCode(200);
    }

    @Test
    public void testDelete() {
        Response response = given().when().delete("https://jsonplaceholder.typicode.com/posts/1");
        response.then().log().all().statusCode(200);
    }
}
