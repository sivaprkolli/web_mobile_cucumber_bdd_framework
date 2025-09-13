package com.wm.webSteps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;

import java.util.List;
import java.util.Map;

public class LoginSteps {

    @Given("user on the login page")
    public void user_on_the_login_page() {
        System.out.println("user_on_the_login_page");
    }

    @When("user login with valid credentials")
    public void user_login_with_valid_credentials() {
        System.out.println("user_login_with_valid_credentials");
    }

    @Then("user on the products page")
    public void user_on_the_products_page() {
        System.out.println("user_on_the_products_page");
    }

    @When("user count the number of displayed products")
    public void user_count_the_number_of_displayed_products() {
        System.out.println("user_count_the_number_of_displayed_products");
    }

    @Then("user should see {int} products on the page")
    public void user_should_see_products_on_the_page(Integer int1) {
        System.out.println("user_should_see_products_on_the_page");
    }

    @When("user login with valid credentials {string} and {string}")
    public void userLoginWithValidCredentialsAnd(String username, String password) {
        System.out.println("username :: " + username);
        System.out.println("password :: " + password);
    }

    @When("user login with valid data")
    public void userLoginWithValidData(DataTable dataTable) {
        List<String> creds = dataTable.row(0);
        System.out.println(creds.size());
        System.out.println(creds.get(0));
        System.out.println(creds.get(1));
        System.out.println(creds.get(2));

    }

    @When("user login with valid data with header")
    public void userLoginWithValidDataWithHeader(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        System.out.println(data);

        for (Map<String, String> map : data){
            System.out.println(map.get("username"));
            System.out.println(map.get("password"));
            System.out.println(map.get("code"));
            System.out.println(map.get("phone"));
        }

    }
}
