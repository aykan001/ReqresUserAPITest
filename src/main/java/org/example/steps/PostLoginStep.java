package org.example.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.example.models.loginmld.LoginResponseModel;
import org.example.models.loginmld.response.Response_Meta;
import org.example.models.loginmld.response._metaCta._MetaCta;
import org.example.services.LoginService;
import org.example.utils.constants.HttpHeaderRequestConstants;
import org.example.utils.constants.HttpHeaderValueConstants;
import org.example.utils.TestContext;
import org.example.utils.constants.LoginResponseConstants;
import org.junit.Assert;

import static org.hamcrest.core.StringContains.containsString;
import static org.junit.Assert.assertNotNull;

public class PostLoginStep extends BaseSteps {

    public PostLoginStep(TestContext context) {
        super(context);
    }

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

    @Then("the response login headers should be valid")
    public void theResponseLoginHeadersShouldBeValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderRequestConstants.CONTENT_TYPE, containsString(HttpHeaderValueConstants.CONTENT_TYPE_VALUE))
                .header(HttpHeaderRequestConstants.SERVER, HttpHeaderValueConstants.SERVER_VALUE)
                .header(HttpHeaderRequestConstants.X_CONTENT_TYPE_OPTIONS, HttpHeaderValueConstants.X_CONTENT_TYPE_OPTIONS_VALUE);
    }

    @Then("the response login detail should be valid")
    public void theResponseLoginDetailShouldBeValid() {
        LoginResponseModel responseModel=context.getResponse().as(LoginResponseModel.class);
        Response_Meta meta=responseModel.get_meta();
        _MetaCta cta=meta.getCta();

        Assert.assertEquals(LoginResponseConstants.LOGIN_TOKEN_VALUE,responseModel.getToken());

        Assert.assertEquals(LoginResponseConstants.LOGIN_META_POWERED_BY_VALUE,meta.getPowered_by());
        Assert.assertEquals(LoginResponseConstants.LOGIN_META_DOCS_URL_VALUE,meta.getDocs_url());
        Assert.assertEquals(LoginResponseConstants.LOGIN_META_UPGRADE_URL_VALUE,meta.getUpgrade_url());
        Assert.assertEquals(LoginResponseConstants.LOGIN_META_EXAMPLE_URL_VALUE,meta.getExample_url());
        Assert.assertEquals(LoginResponseConstants.LOGIN_META_VARIANT_VALUE,meta.getVariant());
        Assert.assertEquals(LoginResponseConstants.LOGIN_META_MESSAGE_VALUE,meta.getMessage());
        Assert.assertEquals(LoginResponseConstants.LOGIN_META_CONTEXT_VALUE,meta.getContext());

        Assert.assertEquals(LoginResponseConstants.LOGIN_META_CTA_LABEL_VALUE,cta.getLabel());
        Assert.assertEquals(LoginResponseConstants.LOGIN_META_CTA_URL_VALUE,cta.getUrl());
    }
    @Then("the response login model should be valid")
    public void theResponseLoginModelShouldBeValid() {
        LoginResponseModel model=context.getResponse().as(LoginResponseModel.class);
        assertNotNull(model);
        verifyLoginResponse(model);
        verifyLogin_MetaResponse(model);
    }
    private static void verifyLoginResponse(LoginResponseModel model){
        assertNotNull(model.getToken());
        assertNotNull(model.get_meta());
    }

    private static void verifyLogin_MetaResponse(LoginResponseModel model){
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
