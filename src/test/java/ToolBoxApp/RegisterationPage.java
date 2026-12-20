package ToolBoxApp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class RegisterationPage {
   static void main(){
       WebDriver driver = new EdgeDriver();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       driver.get("https://practicesoftwaretesting.com/");
       driver.manage().window().maximize();

       driver.findElement(By.cssSelector("a.nav-link[data-test='nav-sign-in']")).click();
       driver.findElement(By.xpath("//a[@data-test='register-link']")).click();
       driver.findElement(By.xpath("//input[@data-test='first-name']")).sendKeys("Sayed Ali");
       driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys("Basir");
       driver.findElement(By.xpath("//input[@id='dob']")).sendKeys("1997-07-01");
       driver.findElement(By.xpath("//select[@id='country']")).click();

       Select countryDropdown = new Select(driver.findElement(By.cssSelector("[data-test='country']")));
       countryDropdown.selectByVisibleText("Canada");

       driver.findElement(By.xpath("//input[@id='postal_code']")).sendKeys("V6B 1A1");
       driver.findElement(By.xpath("//input[@data-test='house_number']")).sendKeys("55");
       driver.findElement(By.xpath("//input[@id='street']")).sendKeys("Water St");
       driver.findElement(By.cssSelector("input#city")).sendKeys("Vancouver");
       driver.findElement(By.xpath("//input[@id='state']")).sendKeys("British Colombia");
       driver.findElement(By.xpath("//input[@data-test='phone']")).sendKeys("6045550121");
       driver.findElement(By.cssSelector("[data-test='email']")).sendKeys("SayedAliBasir123@gmail.com");
       driver.findElement(By.xpath("//input[@id='password']")).sendKeys("AliMaryam@09876");
       driver.findElement(By.xpath("//button[@data-test='register-submit']")).click();





   }
}
