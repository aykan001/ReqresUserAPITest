package org.example.services;

import io.cucumber.datatable.DataTable;
import io.restassured.response.ValidatableResponse;
import org.example.bodys.LoginBody;
import org.example.bodys.RegisterBody;
import org.example.clients.LoginClient;

import java.util.Map;

public class LoginService {
    public static ValidatableResponse setLoginDetail(String email,String password){
        LoginBody body=new LoginBody();
        body.setEmail(email);
        body.setPassword(password);
        return LoginClient.setLogin(body);

    }
    public static ValidatableResponse setLoginDataTableDetail(DataTable table){
        Map<String ,String> data=table.asMap();
        RegisterBody body=new RegisterBody();
        body.setEmail(data.get("email"));
        body.setPassword(data.get("password"));
        return LoginClient.setLogin(body);
    }
}
