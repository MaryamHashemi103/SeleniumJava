package DropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;
import java.time.Duration;

public class BootstrapDropDown {
    static void main() {
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.playwrightautomation.com/practice.html?utm_source=chatgpt.com#section-dropdowns");
        driver.findElement(By.xpath("//div[@class='bd-select-trigger']")).click();
        WebElement opt1 = driver.findElement(By.xpath("//li[text()='QA Lead']"));
        Actions action = new Actions(driver);
        action.moveToElement(opt1).click().perform();

    }
}
