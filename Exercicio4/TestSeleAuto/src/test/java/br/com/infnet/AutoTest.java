package br.com.infnet;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AutoTest extends BasTest {
    private final String url = "https://automationexercise.com";
    private final String name = "Novo Usuario Teste";
    private final String email = "novo.usuario" + System.currentTimeMillis() + "@teste.com";
    private final String password = "password123";

    @Test
    public void testUserRegistrationAndLogin() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // Acessa a URL
        driver.get(url);

        // Fluxo de cadastro
        homePage.clickSignupLoginLink();
        loginPage.fillSignupForm(name, email);
        loginPage.fillAccountDetails(password, "Primeiro", "Sobrenome");

        // Validação e Continuação
        loginPage.clickContinue();

        // Validação do nome de usuário após o login
        Assert.assertEquals(homePage.getLoggedInUserName(), name);

        // Fluxo de logout
        loginPage.logout();

        // Fluxo de login
        homePage.clickSignupLoginLink();
        loginPage.fillLoginForm(email, password);

        // Validação final do login
        Assert.assertEquals(homePage.getLoggedInUserName(), name);
    }

    @Test
    public void testInvalidLogin() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        driver.get(url);
        homePage.clickSignupLoginLink();
        loginPage.fillLoginForm("email_invalido@teste.com", "senha_invalida");

        Assert.assertEquals(loginPage.getLoginErrorMessage(), "Your email or password is incorrect");
    }
}