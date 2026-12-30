package ScreenShot_Headless_BadSSLTesting;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;


public class ScreenShotFromToolBox {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait waite = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://practicesoftwaretesting.com/contact");

        TakesScreenshot screenShot = (TakesScreenshot) driver;
        Thread.sleep(3000);
        File tookenScreenShot = screenShot.getScreenshotAs(OutputType.FILE);
        File screenShotFile = new File(System.getProperty("user.dir")+ "\\screen\\homePage.png");
        if(screenShotFile.exists()){
            screenShotFile.delete();
        }

            boolean result =  tookenScreenShot.renameTo(screenShotFile);
            System.out.println(result);
            System.out.println(screenShotFile.getAbsolutePath());


    }
}
