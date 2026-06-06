package org.example.services;

import io.cucumber.datatable.DataTable;
import io.restassured.response.ValidatableResponse;
import org.example.bodys.UpdateUserBody;
import org.example.clients.UserClient;

import java.util.Map;

public class UserService {

    public static ValidatableResponse getUserDetail(String id){
        return UserClient.getUser(id);
    }
    public static ValidatableResponse getWrongUserDetail(String id){
        return UserClient.getWrongUser(id);
    }
    public static ValidatableResponse updateUserDetail(String name,String job){
        UpdateUserBody body=new UpdateUserBody();
        body.setName(name);
        body.setJob(job);
        return UserClient.updateUser(body);
    }
    public static ValidatableResponse updateUsersDataTableDeatil(DataTable table){
        Map<String,String> data=table.asMap();
        UpdateUserBody body=new UpdateUserBody();
        body.setName(data.get("name"));
        body.setJob(data.get("job"));
        return UserClient.updateUser(body);
    }
    public static ValidatableResponse deleteUserDetail(String id){
        return UserClient.deleteUser(id);
    }
    public static ValidatableResponse getWrongAuthUserDetail(String id){return UserClient.getWrongAuthUser(id);}
    public static ValidatableResponse getNoAuthUserDetail(String id){return UserClient.getNoAuthUser(id);}

}
