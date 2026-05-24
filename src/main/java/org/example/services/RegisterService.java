package org.example.services;

import io.cucumber.datatable.DataTable;
import io.restassured.response.ValidatableResponse;
import org.example.bodys.RegisterBody;
import org.example.clients.RegisterClient;

import java.util.Map;

public class RegisterService {

    public static ValidatableResponse setOneRegisterDetail(String email,String password){
        RegisterBody body=new RegisterBody();
        body.setEmail(email);
        body.setPassword(password);
        return  RegisterClient.setRegister(body);
    }
    public static ValidatableResponse setRegisterDatatableDetail(DataTable table){
        Map<String,String> data=table.asMap();
        RegisterBody body=new RegisterBody();
        body.setEmail(data.get("email"));
        body.setPassword(data.get("password"));
        return RegisterClient.setRegister(body);
    }
    public static ValidatableResponse setRegisterDetail(String email,String password){
        RegisterBody body=new RegisterBody();
        body.setEmail(email);
        body.setPassword(password);
        return RegisterClient.setRegister(body);

    }
}
