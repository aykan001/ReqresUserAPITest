package org.example.steps;

import io.cucumber.java.en.*;
import org.example.models.usermdl.UserResponseModel;
import org.example.services.UserService;
import org.example.utils.HttpHeaderKeys;
import org.example.utils.HttpHeaderValues;
import org.example.utils.ResponseValidator;
import org.example.utils.TestContext;


import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class GetUserStep {

    TestContext context;

    public GetUserStep(TestContext context) {
        this.context = context;
    }
    @Given("a valid user id {string} is provided")
    public void validUserID(String id) {
        context.setUserId(id);
    }
    @When("a GET request is sent to the user endpoint")
    public void getRequestUserEndpoint() {

        String id = context.getUserId();

        context.setResponse(
                UserService.getUserDetail(id)
                        .extract()
                        .response()
        );
    }
    @Then("the response user schema should be valid")
    public void theResponseSchemaShouldBeValid() {

        context.getResponse()
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/getUser-schema.json"));
    }
    @Then("the response user headers should be valid")
    public void theResponseHeadersShouldBeValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderKeys.CONTENT_TYPE,
                        HttpHeaderValues.CONTENT_TYPE_VALUE)
                .header(HttpHeaderKeys.SERVER,
                        HttpHeaderValues.SERVER_VALUE)
                .header(HttpHeaderKeys.X_CONTENT_TYPE_OPTIONS,
                        HttpHeaderValues.X_CONTENT_TYPE_OPTIONS_VALUE);
    }

    @When("a GET request is sent to the wrong user endpoint")
    public void aGETRequestIsSentToTheWrongUserEndpoint() {
        String id = context.getUserId();
        UserService.getWrongUserDetail(id);
    }

    @Then("the response user model should be valid")
    public void theResponseUserModelShouldBeValid() {
        UserResponseModel model=context.getResponse()
                .as(UserResponseModel.class);
        ResponseValidator.validateUserResponseModel(model);
    }
}