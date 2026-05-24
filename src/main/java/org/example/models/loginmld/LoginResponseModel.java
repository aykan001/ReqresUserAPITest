package org.example.models.loginmld;

import lombok.Data;
import org.example.models.loginmld.response.Response_Meta;

@Data
public class LoginResponseModel {
    private String token;
    private Response_Meta _meta;
}
