package br.com.infnet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    @FindBy(css = "input[data-qa='signup-name']")
    WebElement signupNameInput;

    @FindBy(css = "input[data-qa='signup-email']")
    WebElement signupEmailInput;

    @FindBy(css = "button[data-qa='signup-button']")
    WebElement signupButton;

    @FindBy(css = "input[data-qa='login-email']")
    WebElement loginEmailInput;

    @FindBy(css = "input[data-qa='login-password']")
    WebElement loginPasswordInput;

    @FindBy(css = "button[data-qa='login-button']")
    WebElement loginButton;

    @FindBy(css = "a[data-qa='continue-button']")
    WebElement continueButton;

    @FindBy(css = "a[href='/logout']")
    WebElement logoutLink;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void fillSignupForm(String name, String email) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(signupNameInput));
        signupNameInput.sendKeys(name);
        signupEmailInput.sendKeys(email);
        signupButton.click();
    }

    public void fillAccountDetails(String password, String firstName, String lastName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_gender1")));

        driver.findElement(By.id("id_gender1")).click();
        driver.findElement(By.id("password")).sendKeys(password);

        new Select(driver.findElement(By.id("days"))).selectByValue("10");
        new Select(driver.findElement(By.id("months"))).selectByValue("3");
        new Select(driver.findElement(By.id("years"))).selectByValue("1990");

        driver.findElement(By.id("first_name")).sendKeys(firstName);
        driver.findElement(By.id("last_name")).sendKeys(lastName);
        driver.findElement(By.id("address1")).sendKeys("Rua Exemplo, 123");
        new Select(driver.findElement(By.id("country"))).selectByValue("United States");
        driver.findElement(By.id("state")).sendKeys("California");
        driver.findElement(By.id("city")).sendKeys("Los Angeles");
        driver.findElement(By.id("zipcode")).sendKeys("90001");
        driver.findElement(By.id("mobile_number")).sendKeys("11999999999");

        driver.findElement(By.cssSelector("button[data-qa='create-account']")).click();
    }

    public void clickContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        continueButton.click();
    }

    public void logout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logoutLink.click();
    }

    public void fillLoginForm(String email, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(loginEmailInput));
        loginEmailInput.sendKeys(email);
        loginPasswordInput.sendKeys(password);
        loginButton.click();
    }

    public String getLoginErrorMessage() {
        return driver.findElement(By.cssSelector(".login-form > form > p")).getText();
    }
}