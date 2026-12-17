package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;

public class ToolBoxApp {
    static void main() {
        WebDriver driver = new EdgeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//button[@data-test='nav-categories']")).click();
        driver.findElement(By.xpath("//a[text()='Hand Tools']")).click();
        List<WebElement> images = driver.findElements(By.tagName("img"));
        System.out.println("Count of images in this page:"+ images.size());
        driver.findElement(By.cssSelector("//img[@class='card-img-top' and @alt='Combination Pliers']")).click();
        if(driver.findElement(By.xpath("//div[@class='col-md-6']/child::h1")).isDisplayed())
            System.out.println("Title test case passed.");
        else
            System.out.println("Title test case failed!");
        driver.close();


    }
}
