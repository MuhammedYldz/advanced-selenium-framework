package com.framework.tests;

import com.framework.api.models.PostRequest;
import com.framework.api.services.JsonPlaceholderService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * This class contains API tests for the JSONPlaceholder service.
 * It validates the creation and retrieval of posts using the Service Object Model.
 */
public class ApiTest {

    private JsonPlaceholderService jsonPlaceholderService;

    /**
     * Initializes the JsonPlaceholderService before the test class runs.
     */
    @BeforeClass
    public void setUp() {
        jsonPlaceholderService = new JsonPlaceholderService();
    }

    @Test(description = "Verify GET Request for JSONPlaceholder")
    public void testGetRequest() {
        Response response = jsonPlaceholderService.getPost(1);

        assertThat(response.getStatusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getInt("userId")).isEqualTo(1);
        assertThat(response.jsonPath().getInt("id")).isEqualTo(1);
    }

    @Test(description = "Verify POST Request for JSONPlaceholder")
    public void testPostRequest() {
        PostRequest payload = PostRequest.builder()
                .title("foo")
                .body("bar")
                .userId(1)
                .build();

        Response response = jsonPlaceholderService.createPost(payload);

        assertThat(response.getStatusCode()).isEqualTo(201);
        assertThat(response.jsonPath().getString("title")).isEqualTo("foo");
        assertThat(response.jsonPath().getString("body")).isEqualTo("bar");
        assertThat(response.jsonPath().getInt("userId")).isEqualTo(1);
    }
}
