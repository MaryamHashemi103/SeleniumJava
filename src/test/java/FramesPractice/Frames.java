package FramesPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Frames {
    static void main() {
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://ui.vision/demo/webtest/frames/");
        driver.manage().window().maximize();

        WebElement frame1 = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
        driver.switchTo().frame(frame1);
        driver.findElement(By.cssSelector("input[name='mytext1']")).sendKeys("Hello my Ali joonam");
        driver.switchTo().parentFrame();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement frame2 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//frame[@src='frame_3.html']")));
        driver.switchTo().frame(frame2);

        WebElement headerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Form Filling Demo Page']")));
        boolean header = headerElement.isDisplayed();
        System.out.println(header);
        //It is not completed!!
    }
}
