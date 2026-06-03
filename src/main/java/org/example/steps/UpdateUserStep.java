package org.example.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.example.models.updateUsermdl.UpdateUserResponseModel;
import org.example.services.UserService;
import org.example.utils.constants.HttpHeaderRequestConstants;
import org.example.utils.constants.HttpHeaderValueConstants;
import org.example.utils.TestContext;
import org.example.utils.constants.UpdateUserResponseConstant;
import org.junit.Assert;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.core.StringContains.containsString;
import static org.junit.Assert.assertNotNull;

public class UpdateUserStep extends BaseSteps {

    public UpdateUserStep(TestContext context) {
        super(context);
    }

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

    @Then("the response update user headers should be valid")
    public void theResponseUpdateUserHeadersShouldBeValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderRequestConstants.CONTENT_TYPE, containsString(HttpHeaderValueConstants.CONTENT_TYPE_VALUE))
                .header(HttpHeaderRequestConstants.SERVER, HttpHeaderValueConstants.SERVER_VALUE)
                .header(HttpHeaderRequestConstants.X_CONTENT_TYPE_OPTIONS, HttpHeaderValueConstants.X_CONTENT_TYPE_OPTIONS_VALUE);
    }
    @Then("the response update user detail should be valid")
    public void theResponseUpdateUserDetailShouldBeValid() {
        UpdateUserResponseModel userResponseModel=context.getResponse().as(UpdateUserResponseModel.class);
        String updateAt=userResponseModel.getUpdatedAt();
        Assert.assertEquals(UpdateUserResponseConstant.UPDATE_USER_NAME_VALUE,userResponseModel.getName());
        Assert.assertEquals(UpdateUserResponseConstant.UPDATE_USER_JOB_VALUE,userResponseModel.getJob());
        Assert.assertNotNull(updateAt);
        Assert.assertFalse(updateAt.isEmpty());
        Assert.assertTrue(
                updateAt.matches(
                        "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}Z$"
                ));
    }
    @Then("the response update user model should be valid")
    public void theResponseUpdateUserModelShouldBeValid() {
        UpdateUserResponseModel model=context.getResponse().as(UpdateUserResponseModel.class);
        assertNotNull(model);
        verifyUpdateUserResponse(model);
        verifyUpdateUser_MetaRepsonse(model);
    }
    private static void verifyUpdateUserResponse(UpdateUserResponseModel model){
        assertNotNull(model.getName());
        assertNotNull(model.getJob());
        assertNotNull(model.getUpdatedAt());
        assertNotNull(model.get_meta());
    }
    private static void verifyUpdateUser_MetaRepsonse(UpdateUserResponseModel model){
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
