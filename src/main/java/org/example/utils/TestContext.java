package org.example.utils;

import io.restassured.response.Response;
import lombok.Data;

@Data
public class TestContext {
    private Response response;
    private String userId;
}
