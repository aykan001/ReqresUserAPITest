package org.example.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.example.models.loginmld.LoginResponseModel;
import org.example.services.LoginService;
import org.example.utils.HttpHeaderKeys;
import org.example.utils.HttpHeaderValues;
import org.example.utils.ResponseValidator;
import org.example.utils.TestContext;

import static org.hamcrest.core.StringContains.containsString;

public class PostLoginStep {
    TestContext context;
    public PostLoginStep(TestContext context){this.context=context;}

    @Given("one user sends login request with {string} and {string}")
    public void oneUserSendLoginRequest(String email,String password){
        context.setResponse(LoginService.setLoginDetail(email,password).extract().response());
    }

    @When("users send login request with {string} and {string}")
    public void usersSendLoginRequestWithAnd(String email, String password) {
        context.setResponse(LoginService.setLoginDetail(email,password).extract().response());
    }

    @When("users send login request")
    public void usersSendLoginRequest(DataTable table) {
        context.setResponse(LoginService.setLoginDataTableDetail(table).extract().response());
    }

    @Then("the response login model should be valid")
    public void theResponseLoginModelShouldBeValid() {
        LoginResponseModel model=context.getResponse().as(LoginResponseModel.class);
        ResponseValidator.validateLoginResponseModel(model);
    }

    @Then("the response login headers should be valid")
    public void theResponseLoginHeadersShouldBeValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderKeys.CONTENT_TYPE, containsString(HttpHeaderValues.CONTENT_TYPE_VALUE))
                .header(HttpHeaderKeys.SERVER,HttpHeaderValues.SERVER_VALUE)
                .header(HttpHeaderKeys.X_CONTENT_TYPE_OPTIONS,HttpHeaderValues.X_CONTENT_TYPE_OPTIONS_VALUE);
    }
}
