package org.example.clients;

import io.restassured.response.ValidatableResponse;
import org.apache.http.HttpStatus;
import org.example.endpoints.LoginEndpoints;

public class LoginClient extends BaseClient{
    public static ValidatableResponse setLogin(Object body){
        return BaseClient.postRequest(LoginEndpoints.SET_LOGIN_ENDPOINT,body).then().statusCode(HttpStatus.SC_OK);
    }
}
