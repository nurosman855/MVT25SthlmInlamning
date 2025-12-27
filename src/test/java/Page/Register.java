package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Register {
    private final WebDriver driver;



    private final String url = "file:///C:/Users/N/Downloads/Register%20(1)/Register.html";

    private final By birth = By.cssSelector(".custom-date");
    private final By firstName = By.cssSelector("#member_firstname");
    private final By lastName= By.cssSelector("#member_lastname");
    private final By email = By.cssSelector("#member_emailaddress");
    private final By confirmEmail = By.cssSelector("#member_confirmemailaddress");
    private final By password = By.cssSelector("#signupunlicenced_password");
    private final By confirmPassword = By.cssSelector("#signupunlicenced_confirmpassword");
    private final By termsCheckbox = By.cssSelector("label[for='sign_up_25']");
    private final By codeEthics = By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']");
    private final By over18 = By.cssSelector("label[for='sign_up_26']");
    private final By submitButton = By.name("join");

    private final By successMessage = By.xpath("//h2[contains(text(),'THANK YOU FOR CREATING AN ACCOUNT')]");
    private final By errorMessage = By.cssSelector("span.field-validation-error");

    private WebElement waitForVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    public Register(WebDriver driver){
        this.driver = driver;



    }

    public void open(){
        driver.get(url);
    }
    //the user fills in vaild registration details

    public void vaildDetails(){
        waitForVisible(birth).sendKeys("15/03/1996");
        driver.findElement(firstName).sendKeys("Nur");
        driver.findElement(lastName).sendKeys("Osman");
        driver.findElement(email).sendKeys("Test@test.com");
        driver.findElement(confirmEmail).sendKeys("Test@test.com");
        driver.findElement(password).sendKeys("Right12345");
        driver.findElement(confirmPassword).sendKeys("Right12345");

    }

    // Scenario outline

    public void fillRegistrationDetails(String lastNameValue, String confirmPasswordValue) {

        //Datum
        waitForVisible(birth).sendKeys("15/03/1996");
        driver.findElement(firstName).sendKeys("Nur");

        // Efternamn . Strys av Scenario outline
         if (lastNameValue!= null && !lastNameValue.isEmpty()) {
             driver.findElement(lastName).sendKeys(lastNameValue);
         }

        driver.findElement(email).sendKeys("Test@test.com");
        driver.findElement(confirmEmail).sendKeys("Test@test.com");

        driver.findElement(password).sendKeys("Right12345");
        driver.findElement(confirmPassword).sendKeys(confirmPasswordValue);


    }



    public void termAndCondition(){
        driver.findElement(termsCheckbox).click();
    }

    public void codeEthics(){
        driver.findElement(codeEthics).click();
    }

    public void over18(){
        driver.findElement(over18).click();
    }

    public void submit() {
        driver.findElement(submitButton).click();
    }

    public boolean isSuccesMessageShown(){
        try{
            return driver.findElement(successMessage).isDisplayed();

        }catch (Exception e){
            return false;
        }
    }


    public String errorMessage (){
        try{
            return driver.findElement(errorMessage).getText();
        }catch (Exception e) {
            return "";
        }

    }





}
