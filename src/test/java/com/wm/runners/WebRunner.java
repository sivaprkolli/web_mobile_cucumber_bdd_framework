package com.wm.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/web_features",
        glue = {"com/wm/webSteps", "com/wm/hooks"},
        //monochrome = true,
        plugin = {"pretty"},
        //tags = "@Regression and not @NewFeature"
        tags = "@LT5"
        //dryRun = true
)
public class WebRunner extends AbstractTestNGCucumberTests {
}
