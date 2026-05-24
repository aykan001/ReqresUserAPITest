package org.example.models.usersmdl;

import lombok.Data;
import org.example.models.usersmdl.response.ResponseData;
import org.example.models.usersmdl.response.ResponseSupport;
import org.example.models.usersmdl.response.Response_Meta;

import java.util.List;

@Data
public class UsersResponseModel {
    private int page;
    private int per_page;
    private int total;
    private int total_pages;
    private List<ResponseData> data;
    private ResponseSupport support;
    private Response_Meta _meta;
}
