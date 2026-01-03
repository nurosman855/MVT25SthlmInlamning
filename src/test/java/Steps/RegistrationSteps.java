package Steps;

import Page.Register;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationSteps {
    private WebDriver driver;
    private Register steps;

    @Before
    public void setUp(){
        String browser= System.getProperty("browser", "chrome");

        if(browser.equalsIgnoreCase("firefox")) {
           driver=new FirefoxDriver();
        }else{
            driver=new ChromeDriver();
        }
        driver.manage().window().maximize();

        steps= new Register(driver);
    }

    @After
   public void tearDown(){
        driver.quit();
    }


    @Given("the user is on registration page")
    public void theUserIsOnRegistrationPage() {
        steps.open();
    }


    @When("the user fills in vaild registration details")
    public void theUserFillsInVaildRegistrationDetails() {
        steps.vaildDetails();
    }

    @And("accept terms and condition")
    public void acceptTermsAndCondition() {
        steps.termAndCondition();
    }

    @And("accept age over eighteen")
    public void acceptAgeOverEighteen() {
        steps.over18();
    }

    @And("accept code of ethics")
    public void acceptCodeOfEthics() {
        steps.codeEthics();
    }

    @And("submit the registration form")
    public void submitTheRegistrationForm() {
        steps.submit();
    }

    @Then("Success message should be shown")
    public void successMessageShouldBeShown() {
        Assertions.assertTrue(steps.isSuccesMessageShown());

        }


    @When("the user fills in registration details with last name {string} and confirms password {string}")
    public void theUserFillsInRegistrationDetailsWithLastNameAndConfirmsPassword(String lastName, String confirmPassword) {
        steps.fillRegistrationDetails(lastName, confirmPassword);
    }

    @Then("an error message contaning {string} should be shown")
    public void anErrorMessageContaningShouldBeShown(String errorMessage) {
        Assertions.assertTrue(
                steps.errorMessage().contains(errorMessage)
        );
    }


    @Then("an errorMessage should be shown")
    public void anErrorMessageShouldBeShown() {
        Assertions.assertTrue(
                steps.errorMessage().contains("You must confirm that you have read and accepted our Terms and Conditions")
        );
    }
}



