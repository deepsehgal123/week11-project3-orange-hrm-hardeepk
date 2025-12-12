package com.orangehrmlive.demo.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;





    public class SmokeRunCukeTest {

        /**
         * Created by Jay Vaghani
         */

        @CucumberOptions(
                features = "src/test/resources/feature",
                glue = "com/nopcommerce/demo/steps",
                plugin = {"html:target/cucumber-reports/cucumber.html",
                        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
                tags = "@smoke"


        )
        public class smokeRunCukeTest extends AbstractTestNGCucumberTests {


        }
    }




