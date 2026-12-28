package UploadFiles;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UploadFileChallenge {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.playwrightautomation.com/practice.html?utm_source=chatgpt.com#section-upload-standard");
        WebDriverWait waite = new WebDriverWait(driver, Duration.ofSeconds(10));

        //Upload single file
        WebElement singleFileInput = driver.findElement(By.xpath("//input[@id='upload-single']"));
        singleFileInput.sendKeys("C:\\Users\\Install\\Desktop\\TestScenario.xlsx");
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        WebElement resetBtn = driver.findElement(By.xpath("//button[@id='btn-reset-single']"));
        jse.executeScript("arguments[0].click()", resetBtn);

        //Upload multiple files
        WebElement multipleFileInput = driver.findElement(By.xpath("//input[@id='upload-multiple']"));
        String file1 = "C:\\Users\\Install\\Desktop\\TestScenario.xlsx";
        String file2 = "C:\\Users\\Install\\Desktop\\site.txt";
        multipleFileInput.sendKeys(file1 + "\n" + file2);

        //Challenge for Uploading multiple files
        WebElement uploadResumBtn = driver.findElement(By.xpath("//input[@id='upload-hidden']"));
        uploadResumBtn.sendKeys("C:\\Users\\Install\\Desktop\\TopNotch.pdf");

        WebElement browsInput = driver.findElement(By.xpath("//input[@id='upload-filechooser']"));
        browsInput.sendKeys("C:\\Users\\Install\\Desktop\\site.txt");


    }
}
