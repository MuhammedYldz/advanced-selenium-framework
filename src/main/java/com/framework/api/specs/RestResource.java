package com.framework.api.specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

/**
 * This class provides reusable Request and Response specifications for RestAssured.
 * It centralizes common configuration like base URI, content type, and logging.
 */
public class RestResource {

    /**
     * Builds and returns a common RequestSpecification.
     * Sets the Base URI, Content Type to JSON, and enables logging of all details.
     * @return The RequestSpecification object.
     */
    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri("https://jsonplaceholder.typicode.com")
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }

    /**
     * Builds and returns a common ResponseSpecification.
     * Enables logging of all response details.
     * @return The ResponseSpecification object.
     */
    public static ResponseSpecification getResponseSpec() {
        return new ResponseSpecBuilder()
                .log(LogDetail.ALL)
                .build();
    }
}
