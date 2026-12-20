package ToolBoxApp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class RegisterationTc03 {
    static void main() {
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();

       driver.findElement(By.cssSelector("a.nav-link[data-test='nav-sign-in']")).click();
        driver.findElement(By.xpath("//a[@data-test='register-link']")).click();
        driver.findElement(By.xpath("//input[@data-test='first-name']")).sendKeys("Ali joonam");
        driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys("Basir");
        driver.findElement(By.xpath("//input[@id='dob']")).sendKeys("1997-07-01");

        driver.findElement(By.xpath("//select[@id='country']")).click();
        Select countryDropdown = new Select(driver.findElement(By.cssSelector("[data-test='country']")));
        countryDropdown.selectByVisibleText("Canada");

        driver.findElement(By.xpath("//input[@id='postal_code']")).sendKeys("V9B 1A3");
        driver.findElement(By.xpath("//input[@data-test='house_number']")).sendKeys("90");
        driver.findElement(By.xpath("//input[@id='street']")).sendKeys("Wast St");
        driver.findElement(By.cssSelector("input#city")).sendKeys("Burnaby");
        driver.findElement(By.xpath("//input[@id='state']")).sendKeys("British Colombia");
        driver.findElement(By.xpath("//input[@data-test='phone']")).sendKeys("60455508900");
        driver.findElement(By.cssSelector("[data-test='email']")).sendKeys("customer@practicesoftwaretesting.com");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("AliMaryam@09876000");
        driver.findElement(By.xpath("//button[@data-test='register-submit']")).click();
        boolean existedEmailErrorMes = driver.findElement(By.xpath("//div[contains(text(), 'A customer with this email address already exists.')]")).isDisplayed();
        String errorMessage = driver.findElement(By.xpath("//div[contains(text(), 'A customer with this email address already exists.')]")).getText();
        if(existedEmailErrorMes) System.out.println("Duplicate email error message is displayed: "+errorMessage);
        else System.out.println("Duplicate email error message is not displayed");

        driver.close();
    }
}
