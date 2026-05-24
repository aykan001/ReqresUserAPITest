package org.example.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.example.models.updateUsermdl.UpdateUserResponseModel;
import org.example.services.UserService;
import org.example.utils.HttpHeaderKeys;
import org.example.utils.HttpHeaderValues;
import org.example.utils.ResponseValidator;
import org.example.utils.TestContext;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.core.StringContains.containsString;

public class UpdateUserStep {
    TestContext context;
    public UpdateUserStep(TestContext context){this.context=context;}

    @Given("user sends update request with {string} and {string}")
    public void userSendsUpdateRequestWithAnd(String name, String job) {
        context.setResponse(UserService.updateUserDetail(name, job).extract().response());
    }

    @Given("users send update request with {string} and {string}")
    public void usersSendUpdateRequestWithAnd(String name, String job) {
        context.setResponse(UserService.updateUserDetail(name,job).extract().response());
    }

    @Given("users send update request with name and job")
    public void usersSendUpdateRequestWithNameAndJob(DataTable table) {
        context.setResponse(UserService.updateUsersDataTableDeatil(table).extract().response());
    }

    @Then("the response update user schema should be valid")
    public void theResponseUpdateUserSchemaShouldBeValid() {
        context.getResponse()
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/updateUser-schema.json"));
    }

    @Then("the response update user model should be valid")
    public void theResponseUpdateUserModelShouldBeValid() {
        UpdateUserResponseModel model=context.getResponse().as(UpdateUserResponseModel.class);
        ResponseValidator.validateUpdateUserRepsonseModel(model);
    }

    @Then("the response update user headers should be valid")
    public void theResponseUpdateUserHeadersShouldBeValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderKeys.CONTENT_TYPE, containsString(HttpHeaderValues.CONTENT_TYPE_VALUE))
                .header(HttpHeaderKeys.SERVER,HttpHeaderValues.SERVER_VALUE)
                .header(HttpHeaderKeys.X_CONTENT_TYPE_OPTIONS,HttpHeaderValues.X_CONTENT_TYPE_OPTIONS_VALUE);
    }
}
