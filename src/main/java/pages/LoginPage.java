package pages;
import java.util.NoSuchElementException;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

    By loginBtn = By.linkText("Signup / Login");
    By email = By.name("email");
    By password = By.name("password");
    By submitBtn = By.xpath("//button[text()='Login']");
    By errorMsg = By.xpath("//p[contains(text(),'incorrect')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public void login(String user, String pass) {
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(user);
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
        driver.findElement(submitBtn).click();
    }

    public boolean isErrorMessageDisplayed() {
        return driver.findElement(errorMsg).isDisplayed();
    }
    
    public boolean isUserLoggedIn() {
        try {
            return driver.findElement(
                By.xpath("//a[contains(text(),'Logged in as')]")
            ).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
     }
    }
    
}
