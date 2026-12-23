package DropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class AutoSuggestiveDropDown {
    static void main() {
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.playwrightautomation.com/practice.html?utm_source=chatgpt.com#section-dropdowns");
        driver.findElement(By.xpath("//input[@name='q']")).sendKeys("sm");
        driver.findElement(By.xpath("//li[text()='Smart Phone']")).click();
    }
}
