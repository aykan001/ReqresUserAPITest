package org.example.models.usermdl;

import lombok.Data;
import org.example.models.usermdl.response.ResponseData;
import org.example.models.usermdl.response.ResponseSupport;
import org.example.models.usermdl.response.Response_Meta;

@Data
public class UserResponseModel {
    private ResponseData data;
    private ResponseSupport support;
    private Response_Meta _meta;
}
