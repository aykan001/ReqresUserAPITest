package org.example.clients;

import io.restassured.response.ValidatableResponse;
import org.apache.http.HttpStatus;
import org.example.endpoints.UserEndpoints;

public class UserClient extends BaseClient{

    public static ValidatableResponse getUser(String id){
        return BaseClient.getRequest(UserEndpoints.GET_USER_ENDPOINT+id).then().statusCode(HttpStatus.SC_OK);
    }
    public static ValidatableResponse updateUser(Object body){
        return BaseClient.putRequest(UserEndpoints.UPDATE_USER_ENDPOINT,body).then().statusCode(HttpStatus.SC_OK);
    }
    public static ValidatableResponse deleteUser(String id){
        return BaseClient.deleteRequest(UserEndpoints.DELETE_USER_ENDPOINT+id).then().statusCode(HttpStatus.SC_NO_CONTENT);
    }
    public static ValidatableResponse getWrongUser(String id){
        return BaseClient.getRequest(UserEndpoints.GET_USER_ENDPOINT+id).then().statusCode(HttpStatus.SC_NOT_FOUND);
    }
}
