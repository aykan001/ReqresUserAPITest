package org.example.services;

import io.restassured.response.ValidatableResponse;
import org.example.clients.UsersClient;

public class UsersService {
    public static ValidatableResponse getUsersDetail(){
        return UsersClient.getUsers();
    }
}
