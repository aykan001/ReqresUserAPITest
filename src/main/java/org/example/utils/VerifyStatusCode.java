package org.example.utils;

import io.cucumber.java.en.*;

import static org.junit.Assert.assertEquals;

public class VerifyStatusCode {

    TestContext context;
    public VerifyStatusCode(TestContext context){this.context=context;}

    @Then("the response status code should be 200")
    public void verifyStatusCode200(){
        int actual= context.getResponse().getStatusCode();
        assertEquals(200,actual);
    }
    @Then("the response status code should be 201")
    public void verifyStatusCode201(){
        int actual= context.getResponse().getStatusCode();
        assertEquals(201,actual);
    }
    @Then("the response status code should be 204")
    public void verifyStatusCode204(){
        int actual= context.getResponse().getStatusCode();
        assertEquals(204,actual);
    }
    @Then("the response status code should be 400")
    public void verifyStatusCode400(){
        int actual= context.getResponse().getStatusCode();
        assertEquals(400,actual);
    }
    @Then("the response status code should be 401")
    public void verifyStatusCode401(){
        int actual= context.getResponse().getStatusCode();
        assertEquals(401,actual);
    }
    @Then("the response status code should be 403")
    public void theResponseStatusCodeShouldBe() {
        int actual=context.getResponse().statusCode();
        assertEquals(403,actual);
    }
    @Then("the response status code should be 404")
    public void verifyStatusCode404(){
        int actual= context.getResponse().getStatusCode();
        assertEquals(404,actual);
    }
    @Then("the response status code should be 500")
    public void verifyStatusCode500(){
        int actual= context.getResponse().getStatusCode();
        assertEquals(500,actual);
    }
    @Then("the response status code should be 501")
    public void verifyStatusCode501(){
        int actual= context.getResponse().getStatusCode();
        assertEquals(501,actual);
    }
    @Then("the response status code should be 504")
    public void verifyStatusCode504(){
        int actual= context.getResponse().getStatusCode();
        assertEquals(504,actual);
    }


}
