package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private final WebDriver driver;
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By getErrorMessage = By.cssSelector("[data-test='error']");
    private final By addBackpackToCart = By.cssSelector("#add-to-cart-sauce-labs-backpack");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void loginAs(String user, String pass){
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage(){
        return driver.findElement(getErrorMessage).getText();
    }

}
