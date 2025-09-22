package br.com.infnet;

import org.apache.commons.io.FileUtils; // Importe esta classe
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        // Obtém o WebDriver da instância de teste
        Object testClass = result.getInstance();
        WebDriver driver = null;
        if (testClass instanceof BasTest) {
            driver = ((BasTest) testClass).driver;
        }

        if (driver instanceof TakesScreenshot) {
            File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Cria um nome de arquivo único
            String methodName = result.getMethod().getMethodName();
            String timestamp = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
            String fileName = methodName + "_" + timestamp + ".png";

            // Define o diretório e o arquivo de destino
            File screenshotsDir = new File("target" + File.separator + "screenshots");
            File destinationFile = new File(screenshotsDir, fileName);

            try {
                // Copia o arquivo para a pasta de destino
                FileUtils.copyFile(screenshotFile, destinationFile);
                System.out.println("Screenshot salvo: " + destinationFile.getAbsolutePath());
            } catch (IOException e) {
                System.out.println("Erro ao salvar o screenshot: " + e.getMessage());
            }
        }
    }
}