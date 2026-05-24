package org.example.models.updateUsermdl;

import lombok.Data;
import org.example.models.updateUsermdl.response.Response_Meta;
import org.example.models.updateUsermdl.response._metaCta._MetaCta;

@Data
public class UpdateUserResponseModel {
    private String name;
    private String job;
    private String updatedAt;
    private Response_Meta _meta;
}
