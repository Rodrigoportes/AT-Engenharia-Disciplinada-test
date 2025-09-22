package br.com.infnet;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(css = "a[href='/login']")
    WebElement signupLoginLink;

    @FindBy(css = "a > b")
    WebElement loggedInAs;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickSignupLoginLink() {
        signupLoginLink.click();
    }

    public String getLoggedInUserName() {
        return loggedInAs.getText();
    }
}