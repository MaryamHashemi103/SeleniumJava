package UploadFiles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UploadFileToDwbSite {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
        WebDriverWait waite = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement uploadBtn = driver.findElement(By.xpath("//input[@id='filesToUpload']"));
        // Upload single file
        //uploadBtn.sendKeys("C:\\Users\\Install\\Desktop\\site.txt");

        //Upload multiple files
        String file1 = "C:\\Users\\Install\\Desktop\\site.txt";
        String file2 = "C:\\Users\\Install\\Desktop\\TestScenario.xlsx";
        uploadBtn.sendKeys(file1 +"\n"+ file2);
    }
}
