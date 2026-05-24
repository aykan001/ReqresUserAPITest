package org.example.clients;

import io.restassured.response.ValidatableResponse;
import org.apache.http.HttpStatus;
import org.example.endpoints.RegisterEndpoints;

public class RegisterClient extends BaseClient{
    public static ValidatableResponse setRegister(Object body){
        return BaseClient.postRequest(RegisterEndpoints.SET_REGISTER_ENDPOINT,body).then().statusCode(HttpStatus.SC_OK);
    }

}
