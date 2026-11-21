package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class WebDriverDemo1 {
    static void main() {
        /* Test case:
        1) open gitHub.com
        2) click on sign in button
        3) enter a userName
        4) enter a password
        5) click on green sign in button
        6) close the webPage
         */
        WebDriver driver = new EdgeDriver();
        driver.get("https://github.com/");
        driver.manage().window().maximize();
        driver.findElement(By.className("signInWrap___-hg2x")).click();
        driver.findElement(By.id("login_field")).sendKeys("Maryamhashemi");
        driver.findElement(By.id("password")).sendKeys("12345678");
        driver.findElement(By.name("commit")).click();
        driver.close();

    }
}
