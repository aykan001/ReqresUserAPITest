package org.example.steps;

import io.cucumber.java.bs.A;
import io.cucumber.java.en.*;
import org.example.models.usersmdl.UsersResponseModel;
import org.example.models.usersmdl.response.ResponseData;
import org.example.services.UsersService;
import org.example.utils.constants.HttpHeaderRequestConstant;
import org.example.utils.constants.HttpHeaderValueConstant;
import org.example.utils.TestContext;
import org.example.utils.constants.UserResponseConstants;
import org.example.utils.constants.UsersResponseConstants;
import org.junit.Assert;

import java.util.List;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.core.StringContains.containsString;
import static org.junit.Assert.*;
import static org.junit.Assert.assertNotNull;

public class GetUsersStep extends BaseSteps {

    public GetUsersStep(TestContext context) {
        super(context);
    }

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

    @When("the response get users headers should be valid")
    public void theResponseUsersHeadersShouldValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderRequestConstant.CONTENT_TYPE, HttpHeaderValueConstant.CONTENT_TYPE_VALUE)
                .header(HttpHeaderRequestConstant.SERVER, HttpHeaderValueConstant.SERVER_VALUE)
                .header(HttpHeaderRequestConstant.X_CONTENT_TYPE_OPTIONS, HttpHeaderValueConstant.X_CONTENT_TYPE_OPTIONS_VALUE);
    }

    @Then("the response get users details should be valid")
    public void theResponseGetUsersHeadersShouldBeValid() {

        UsersResponseModel usersResponse =
                context.getResponse().as(UsersResponseModel.class);

        Assert.assertEquals(
                UsersResponseConstants.USERS_PAGE_VALUE,
                usersResponse.getPage());

        Assert.assertEquals(
                UsersResponseConstants.USERS_PER_PAGE_VALUE,
                usersResponse.getPer_page());

        Assert.assertEquals(
                UsersResponseConstants.USERS_TOTAL_VALUE,
                usersResponse.getTotal());

        Assert.assertEquals(
                UsersResponseConstants.USERS_TOTAL_PAGES,
                usersResponse.getTotal_pages());

        verifyUsersResponseDetail(usersResponse);

    }
    private static void verifyUsersResponseDetail(UsersResponseModel usersResponse){
        List<ResponseData> users = usersResponse.getData();

        ResponseData firstUser = users.get(0);

        Assert.assertEquals(
                UsersResponseConstants.USERS_DATA_LIST_ONE_ID_VALUE,
                firstUser.getId());

        Assert.assertEquals(
                UsersResponseConstants.USERS_DATA_LIST_ONE_ID_EMAIL_VALUE,
                firstUser.getEmail());

        Assert.assertEquals(
                UsersResponseConstants.USERS_DATA_LIST_ONE_ID_FIRST_NAME_VALUE,
                firstUser.getFirst_name());

        Assert.assertEquals(
                UsersResponseConstants.USERS_DATA_LIST_ONE_ID_LAST_NAME_VALUE,
                firstUser.getLast_name());

        Assert.assertEquals(
                UsersResponseConstants.USERS_DATA_LIST_ONE_ID_AVATAR_VALUE,
                firstUser.getAvatar());

        ResponseData thirdUser = users.get(2);

        Assert.assertEquals(
                UsersResponseConstants.USERS_DATA_LIST_THREE_ID_VALUE,
                thirdUser.getId());

        Assert.assertEquals(
                UsersResponseConstants.USERS_DATA_LIST_THREE_ID_EMAIL_VALUE,
                thirdUser.getEmail());

        Assert.assertEquals(
                UsersResponseConstants.USERS_DATA_LIST_THREE_ID_FIRST_NAME_VALUE,
                thirdUser.getFirst_name());

        Assert.assertEquals(
                UsersResponseConstants.USERS_DATA_LIST_THREE_ID_LAST_NAME_VALUE,
                thirdUser.getLast_name());

        Assert.assertEquals(
                UsersResponseConstants.USERS_DATA_LIST_THREE_ID_AVATAR_VALUE,
                thirdUser.getAvatar());

        Assert.assertEquals(6, users.size());
    }

    @Then("the users response model should be valid")
    public void theUsersResponseModelShouldBeValid() {
        UsersResponseModel model=context.getResponse().as(UsersResponseModel.class);
        assertNotNull(model);

        verifyUsersResponse(model);
        verfiyUsersDataResponse(model);
        verifyUsersSupportResponse(model);
        verifyUsersMetaResponse(model);
    }
    private static void verifyUsersResponse(UsersResponseModel model){
        assertTrue(model.getPage() > 0);
        assertTrue(model.getPer_page() > 0);
        assertTrue(model.getTotal() > 0);
        assertFalse(model.getData().isEmpty());
    }


    private static void verifyUsersMetaResponse(UsersResponseModel model) {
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

    private static void verifyUsersSupportResponse(UsersResponseModel model) {
        assertNotNull(model.getSupport());
        assertNotNull(model.getSupport().getUrl());
        assertNotNull(model.getSupport().getText());
    }

    private static void verfiyUsersDataResponse(UsersResponseModel model) {
        for (ResponseData users : model.getData()) {

            assertNotNull(users.getId());
            assertNotNull(users.getEmail());
            assertNotNull(users.getFirst_name());
            assertNotNull(users.getLast_name());
            assertNotNull(users.getAvatar());

        }
    }

}
