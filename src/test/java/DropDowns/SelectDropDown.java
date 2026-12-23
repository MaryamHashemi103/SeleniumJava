package DropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class SelectDropDown {
    static void main(){
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.playwrightautomation.com/practice.html?utm_source=chatgpt.com#section-dropdowns");
        WebElement country = driver.findElement(By.xpath("//select[@id='country']"));
        Select countrySelect = new Select(country);
        countrySelect.selectByVisibleText("Japan");

        WebElement animal = driver.findElement(By.xpath("//select[@id='sorted-list']"));
        Select animalSelect = new Select(animal);
        animalSelect.selectByValue("lion");

        driver.quit();
    }
}
