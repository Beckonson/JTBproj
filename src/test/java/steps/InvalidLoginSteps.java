package steps;

import io.cucumber.java.en.Then;

import java.util.List;
import java.util.Map;

public class InvalidLoginSteps {
    @Then("the user enters email and password and clicks on login then sees the error message")
    public void the_user_enters_email_and_password_and_clicks_on_login_then_sees_the_error_message(io.cucumber.datatable.DataTable dataTable) {
        // Write code here that turns the phrase above into concrete actions
        // For automatic transformation, change DataTable to one of
        // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
        // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
        // Double, Byte, Short, Long, BigInteger or BigDecimal.
        //
        // For other transformations you can register a DataTableType.
        List<Map<String, String>> wrongCredentials = dataTable.asMaps();
        for (Map<String, String> data : wrongCredentials) {
            String email = data.get("email");
            String passwd = data.get("password");
            String errormsg = data.get("errorMessage");
        }
    }
}

