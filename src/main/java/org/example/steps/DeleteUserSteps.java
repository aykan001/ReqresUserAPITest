package org.example.steps;

import io.cucumber.java.en.*;
import org.example.services.UserService;
import org.example.utils.TestContext;
import org.example.utils.constants.HttpHeaderRequestConstants;
import org.example.utils.constants.HttpHeaderValueConstants;
import org.junit.Assert;

public class DeleteUserSteps extends BaseSteps{

    public DeleteUserSteps(TestContext context) {super(context);}

    @Given("a Delete request is sent to the user {string} endpoint")
    public void aDeleteRequestIsSentToTheUserEndpoint(String  id) {
        context.setResponse(UserService.deleteUserDetail(id).extract().response());
    }

    @And("the response delete request should be valid")
    public void theResponseDeleteRequestShoulBeValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderRequestConstants.DELETE_SERVER, HttpHeaderValueConstants.DELETE_SERVER_VALUE)
                .header(HttpHeaderRequestConstants.DELETE_X_CONTENT_TYPE_OPTIONS, HttpHeaderValueConstants.DELETE_X_CONTENT_TYPE_OPTIONS_VALUE)
                .header(HttpHeaderRequestConstants.DELETE_CF_CACHE_STATUS, HttpHeaderValueConstants.DELETE_CF_CACHE_STATUS_VALUE);
    }

    @And("the response delete detail should be valid")
    public void theResponseDeleteDetailShouldBeValid() {
        Assert.assertTrue(context.getResponse().getBody().asString().isEmpty());
    }
}
