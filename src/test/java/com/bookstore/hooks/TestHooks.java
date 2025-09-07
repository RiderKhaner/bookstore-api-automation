package com.bookstore.hooks;

import com.bookstore.api.ApiClient;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.springframework.beans.factory.annotation.Autowired;

public class TestHooks {

    @Autowired
    ApiClient apiClient;

    @AfterStep
    public void afterStep(Scenario scenario){
        if(scenario.isFailed()){
            if(apiClient.getResponse() != null)
                scenario.log(apiClient.getResponse().getBody().prettyPrint());
        }
    }
}
