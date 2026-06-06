package org.example.steps;

import io.cucumber.java.en.*;
import org.example.models.usermdl.UserResponseModel;
import org.example.models.usermdl.response.ResponseData;
import org.example.services.UserService;
import org.example.utils.constants.HttpHeaderRequestConstants;
import org.example.utils.constants.HttpHeaderValueConstants;
import org.example.utils.TestContext;
import org.example.utils.constants.UserResponseConstants;
import org.junit.Assert;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.junit.Assert.assertNotNull;

public class GetUserStep extends BaseSteps {

    public GetUserStep(TestContext context) {
        super(context);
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
                .header(HttpHeaderRequestConstants.CONTENT_TYPE,
                        HttpHeaderValueConstants.CONTENT_TYPE_VALUE)
                .header(HttpHeaderRequestConstants.SERVER,
                        HttpHeaderValueConstants.SERVER_VALUE)
                .header(HttpHeaderRequestConstants.X_CONTENT_TYPE_OPTIONS,
                        HttpHeaderValueConstants.X_CONTENT_TYPE_OPTIONS_VALUE);
    }

    @When("a GET request is sent to the wrong user endpoint")
    public void aGETRequestIsSentToTheWrongUserEndpoint() {
        String id = context.getUserId();
        UserService.getWrongUserDetail(id);
    }
    @Then("verify user response due to user detail")
    public void verifyUserResponseDueToUserDetail() {
        int expectedUserId =Integer.parseInt(context.getUserId());
        UserResponseModel userResponse =context.getResponse().as(UserResponseModel.class);
        ResponseData userIndex = userResponse.getData();

        Assert.assertEquals(expectedUserId, userIndex.getId());
        Assert.assertEquals(UserResponseConstants.USER_EMAIL_VALUE, userIndex.getEmail());
        Assert.assertEquals(UserResponseConstants.USER_FIRST_NAME_VALUE,userIndex.getFirst_name());
        Assert.assertEquals(UserResponseConstants.USER_LAST_NAME_VALUE,userIndex.getLast_name());
        Assert.assertEquals(UserResponseConstants.USER_AVATAR_VALUE,userIndex.getAvatar());
    }
    @Then("the user response model should be valid")
    public void theUserResponseModelShouldBeValid() {
        UserResponseModel model=context.getResponse().as(UserResponseModel.class);
        assertNotNull(model);

        verifyUserData(model);
        verifyUserSupport(model);
        verifyUser_Meta(model);
    }
    @When("a GET request is sent to the wrong auth user endpoint")
    public void aGETRequestIsSentToTheWrongAuthUserEndpoint() {
        String id= context.getUserId();
        context.setResponse(
                UserService.getWrongAuthUserDetail(id)
                        .extract()
                        .response()
        );
    }
    @When("a GET request is sent to the missing auth user endpoint")
    public void aGetRequestIsSentToTheMissingAuthUserEndpoint(){
        String id= context.getUserId();
        context.setResponse(
                UserService.getNoAuthUserDetail(id)
                        .extract()
                        .response()
        );
    }

    private static void verifyUserData(UserResponseModel model){
        assertNotNull(model.getData());
        assertNotNull(model.getData().getId());
        assertNotNull(model.getData().getEmail());
        assertNotNull(model.getData().getFirst_name());
        assertNotNull(model.getData().getLast_name());
        assertNotNull(model.getData().getAvatar());

    }
    private static void  verifyUserSupport(UserResponseModel model){
        assertNotNull(model.getSupport());
        assertNotNull(model.getSupport().getUrl());
        assertNotNull(model.getSupport().getText());
    }
    private static void verifyUser_Meta(UserResponseModel model){
        assertNotNull(model.get_meta());
        assertNotNull(model.get_meta().getPowered_by());
        assertNotNull(model.get_meta().getDocs_url());
        assertNotNull(model.get_meta().getUpgrade_url());
        assertNotNull(model.get_meta().getExample_url());
        assertNotNull(model.get_meta().getVariant());
        assertNotNull(model.get_meta().getMessage());
        assertNotNull(model.get_meta().getCta());
        assertNotNull(model.get_meta().getContext());

        assertNotNull(model.get_meta().getCta().getLabel());
        assertNotNull(model.get_meta().getCta().getUrl());
    }


}