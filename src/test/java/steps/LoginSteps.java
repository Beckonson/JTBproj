package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.CommonMethods;

import java.time.Duration;

public class LoginSteps extends CommonMethods {
   //WebDriver driver;
// we don't need line 14 since weinkerited the property of the common method
    @Given("user navigate to JTB application")
    public void user_navigate_to_jtb_application() {
        driver = new ChromeDriver();
        driver.get("https://jtb-admin-frontend.verxid.site/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @When("when user enter admin email and password")
    public void when_user_enter_admin_email_and_password() {
        driver.findElement(By.xpath("//input[@placeholder='e.g example@email.com']")).sendKeys("idreesbalaumar+55@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='e.g xxxxxxxx']")).sendKeys("Password@1");

        System.out.println("my test passed");
    }
    @When("user clicks on login")
    public void user_clicks_on_login() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
    @Then("user is successfully logged in")
    public void user_is_successfully_logged_in() {
        System.out.println("my test passes");
    }
}
