package org.example.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.example.models.registermdl.RegisterResponseModel;
import org.example.models.registermdl.response.Response_Meta;
import org.example.models.registermdl.response._metaCta._MetaCta;
import org.example.services.RegisterService;
import org.example.utils.constants.HttpHeaderRequestConstants;
import org.example.utils.constants.HttpHeaderValueConstants;
import org.example.utils.TestContext;
import org.example.utils.constants.RegisterResponseConstants;
import org.junit.Assert;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.core.StringContains.containsString;
import static org.junit.Assert.assertNotNull;

public class PostRegisterStep extends BaseSteps {

    public PostRegisterStep(TestContext context) {
        super(context);
    }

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
    @Then("the response register headers should be valid")
    public void theResponseRegisterHeadersShouldBeValid() {
        context.getResponse()
                .then()
                .header(HttpHeaderRequestConstants.CONTENT_TYPE, containsString(HttpHeaderValueConstants.CONTENT_TYPE_VALUE))
                .header(HttpHeaderRequestConstants.SERVER, HttpHeaderValueConstants.SERVER_VALUE)
                .header(HttpHeaderRequestConstants.X_CONTENT_TYPE_OPTIONS, HttpHeaderValueConstants.X_CONTENT_TYPE_OPTIONS_VALUE);
    }

    @Then("the response register detail should be valid")
    public void theResponseRegisterDetailShouldBeValid() {
        RegisterResponseModel responseModel=context.getResponse().as(RegisterResponseModel.class);
        Response_Meta meta=responseModel.get_meta();
        _MetaCta cta=meta.getCta();

        Assert.assertEquals(RegisterResponseConstants.REGISTER_ID_VALUE,responseModel.getId());
        Assert.assertEquals(RegisterResponseConstants.REGISTER_TOKEN_VALUE,responseModel.getToken());

        Assert.assertEquals(RegisterResponseConstants.REGISTER_META_POWERED_BY_VALUE,meta.getPowered_by());
        Assert.assertEquals(RegisterResponseConstants.REGISTER_META_DOCS_URL_VALUE,meta.getDocs_url());
        Assert.assertEquals(RegisterResponseConstants.REGISTER_META_UPGRADE_URL_VALUE,meta.getUpgrade_url());
        Assert.assertEquals(RegisterResponseConstants.REGISTER_META_EXAMPLE_URL_VALUE,meta.getExample_url());
        Assert.assertEquals(RegisterResponseConstants.REGISTER_META_VARIANT_VALUE,meta.getVariant());
        Assert.assertEquals(RegisterResponseConstants.REGISTER_META_MESSAGE_VALUE,meta.getMessage());
        Assert.assertEquals(RegisterResponseConstants.REGISTER_META_CONTEXT_VALUE,meta.getContext());

        Assert.assertEquals(RegisterResponseConstants.REGISTER_META_CTA_LABEL_VALUE,cta.getLabel());
        Assert.assertEquals(RegisterResponseConstants.REGISTER_META_CTA_URL_VALUE,cta.getUrl());
    }
    @Then("the response register model should be valid")
    public void theResponseRegisterModelShouldBeValid() {
        RegisterResponseModel model=context.getResponse().as(RegisterResponseModel.class);
        assertNotNull(model);
        verifyRegisterResponse(model);
        verifyRegister_MetaResponse(model);
    }
    private static void verifyRegisterResponse(RegisterResponseModel model){
        assertNotNull(model.getId());
        assertNotNull(model.getToken());
        assertNotNull(model.get_meta());
    }
    private static void verifyRegister_MetaResponse(RegisterResponseModel model){
        assertNotNull(model.get_meta().getPowered_by());
        assertNotNull(model.get_meta().getDocs_url());
        assertNotNull(model.get_meta().getUpgrade_url());
        assertNotNull(model.get_meta().getExample_url());
        assertNotNull(model.get_meta().getVariant());
        assertNotNull(model.get_meta().getMessage());
        assertNotNull(model.get_meta().getContext());
        assertNotNull(model.get_meta().getContext());

        assertNotNull(model.get_meta().getCta().getLabel());
        assertNotNull(model.get_meta().getCta().getUrl());
    }

}
