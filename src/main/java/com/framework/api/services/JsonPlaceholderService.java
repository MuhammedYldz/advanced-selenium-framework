package com.framework.api.services;

import com.framework.api.models.PostRequest;
import com.framework.api.specs.RestResource;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

/**
 * This class represents the Service Object Model for the JSONPlaceholder API.
 * It encapsulates the business logic for interacting with the /posts endpoint.
 */
public class JsonPlaceholderService {

    /**
     * Sends a POST request to create a new post.
     * @param payload The PostRequest object containing the data to be sent.
     * @return The API response.
     */
    public Response createPost(PostRequest payload) {
        return given(RestResource.getRequestSpec())
                .body(payload)
                .when()
                .post("/posts")
                .then()
                .spec(RestResource.getResponseSpec())
                .extract()
                .response();
    }

    /**
     * Sends a GET request to retrieve a post by its ID.
     * @param id The ID of the post to retrieve.
     * @return The API response.
     */
    public Response getPost(int id) {
        return given(RestResource.getRequestSpec())
                .when()
                .get("/posts/" + id)
                .then()
                .spec(RestResource.getResponseSpec())
                .extract()
                .response();
    }
}
