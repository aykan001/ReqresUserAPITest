package org.example.clients;


import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.example.endpoints.BaseEndpoints;
import org.example.utils.constants.HttpHeaderRequestConstants;
import org.example.utils.constants.HttpHeaderValueConstants;

import static io.restassured.RestAssured.*;

public class BaseClient {

    protected static RequestSpecification spec(){
        return new RequestSpecBuilder()
                .setBaseUri(BaseEndpoints.REQRES_ENDPOINT)
                .setContentType(ContentType.JSON)
                .addHeader(HttpHeaderRequestConstants.X_API_KEY, HttpHeaderValueConstants.X_API_KEY_VALUE)
                .build();
    }
    protected static RequestSpecification noAuthSpec(){
        return new RequestSpecBuilder()
                .setBaseUri(BaseEndpoints.REQRES_ENDPOINT)
                .setContentType(ContentType.JSON)
                .build();
    }
    protected static RequestSpecification wrongAuthSpec(){
        return new  RequestSpecBuilder()
                .setBaseUri(BaseEndpoints.REQRES_ENDPOINT)
                .setContentType(ContentType.JSON)
                .addHeader(HttpHeaderRequestConstants.X_API_KEY,HttpHeaderValueConstants.WRONG_X_API_KEY_VALUE)
                .build();
    }

    public static Response getRequest(String endpoint){
        return given()
                .spec(spec())
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }
    public static Response postRequest(String endpoint,Object body){
        return given()
                .spec(spec())
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }
    public static Response putRequest(String endpoint, Object body){
        return given()
                .spec(spec())
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }
    public static Response deleteRequest(String endpoint){
        return given()
                .spec(spec())
                .when()
                .delete(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }
    protected static Response getWrongAuthRequest(String endpoint){
        return given()
                .spec(wrongAuthSpec())
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }
    public static Response getNoAuthRequest(String endpoint){
        return given()
                .spec(noAuthSpec())
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

}
