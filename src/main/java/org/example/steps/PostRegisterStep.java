package org.example.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.example.models.registermdl.RegisterResponseModel;
import org.example.services.RegisterService;
import org.example.utils.HttpHeaderKeys;
import org.example.utils.HttpHeaderValues;
import org.example.utils.ResponseValidator;
import org.example.utils.TestContext;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.core.StringContains.containsString;

public class PostRegisterStep {
    TestContext context;
    public PostRegisterStep(TestContext context){this.context=context;}

    @Given("user send register request with {string} and {string}")
    public void userSendRegisterRequestWithAnd(String email, String password) {
        context.setResponse(RegisterService.setOneRegisterDetail(email,password).extract().response());
    }

    @When("user sends register request")
    public void userSendsRegisterRequest(DataTable table){
        context.setResponse(RegisterService.setRegisterDatatableDetail(table)
                .extract().response());
    }

    @When("user sends register request with {string} and {string}")
    public void userSendsRegisterRequestWithAnd(String email, String password) {
        context.setResponse(RegisterService.setRegisterDetail(email,password).extract().response());
    }

    @Then("the response register schema should be valid")
    public void theResponseRegisterSchemaShouldBeValid() {
        context.getResponse()
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/postRegister-schema.json"));
    }

    @Then("the response register model should be valid")
    public void theResponseRegisterModelShouldBeValid() {
        RegisterResponseModel model=context.getResponse().as(RegisterResponseModel.class);
        ResponseValidator.validateRegisterResponseModel(model);
    }

    @Then("the response register headers should be valid")
    public void theResponseRegisterHeadersShouldBeValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderKeys.CONTENT_TYPE, containsString(HttpHeaderValues.CONTENT_TYPE_VALUE))
                .header(HttpHeaderKeys.SERVER,HttpHeaderValues.SERVER_VALUE)
                .header(HttpHeaderKeys.X_CONTENT_TYPE_OPTIONS,HttpHeaderValues.X_CONTENT_TYPE_OPTIONS_VALUE);
    }
}
