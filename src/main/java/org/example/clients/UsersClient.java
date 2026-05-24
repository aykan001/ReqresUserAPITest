package org.example.clients;

import io.restassured.response.ValidatableResponse;
import org.apache.http.HttpStatus;
import org.example.endpoints.UserEndpoints;

public class UsersClient extends BaseClient{
    public static ValidatableResponse getUsers(){
        return BaseClient.getRequest(UserEndpoints.GET_USERS_ENDPOINT).then().statusCode(HttpStatus.SC_OK);
    }
}
