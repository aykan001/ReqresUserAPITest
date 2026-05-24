package org.example.steps;

import io.cucumber.java.en.*;
import org.example.models.usersmdl.UsersResponseModel;
import org.example.services.UsersService;
import org.example.utils.HttpHeaderKeys;
import org.example.utils.HttpHeaderValues;
import org.example.utils.ResponseValidator;
import org.example.utils.TestContext;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.core.StringContains.containsString;

public class GetUsersStep {
    TestContext context;
    public GetUsersStep(TestContext context){this.context=context;}

    @Given("a Get request is sent to the users endpoint")
    public void getRequestSentUsersEndpoint(){
        context.setResponse(UsersService.getUsersDetail()
                .extract()
                .response());
    }
    @When("the response users schema should valid")
    public void theResponseUsersSchemaShouldValid() {
        context.getResponse()
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/getUsers-schema.json"));
    }

    @When("the response users headers should valid")
    public void theResponseUsersHeadersShouldValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderKeys.CONTENT_TYPE, HttpHeaderValues.CONTENT_TYPE_VALUE)
                .header(HttpHeaderKeys.SERVER,HttpHeaderValues.SERVER_VALUE)
                .header(HttpHeaderKeys.X_CONTENT_TYPE_OPTIONS,HttpHeaderValues.X_CONTENT_TYPE_OPTIONS_VALUE);
    }

    @Then("the user response model should be valid")
    public void theUserResponseModelShouldBeValid() {
        UsersResponseModel model=context.getResponse().as(UsersResponseModel.class);
        ResponseValidator.validateUsersResponseModel(model);
    }

    @Then("the response get users headers should be valid")
    public void theResponseGetUsersHeadersShouldBeValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderKeys.CONTENT_TYPE, containsString(HttpHeaderValues.CONTENT_TYPE_VALUE))
                .header(HttpHeaderKeys.SERVER,HttpHeaderValues.SERVER_VALUE)
                .header(HttpHeaderKeys.X_CONTENT_TYPE_OPTIONS,HttpHeaderValues.X_CONTENT_TYPE_OPTIONS_VALUE);
    }
}
