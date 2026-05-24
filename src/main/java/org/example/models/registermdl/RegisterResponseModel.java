package org.example.models.registermdl;

import lombok.Data;
import org.example.models.registermdl.response.Response_Meta;

@Data
public class RegisterResponseModel {
    private int id;
    private String token;
    private Response_Meta _meta;
}
