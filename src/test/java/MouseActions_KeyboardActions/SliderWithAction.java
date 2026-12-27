package MouseActions_KeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class SliderWithAction {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.navigate().to("https://testautomationpractice.blogspot.com/");

        Actions action = new Actions(driver);
        WebElement leftSliderBtn = driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default'][1]"));
        //Approach 1 : moving with offset
        //action.clickAndHold(leftSliderBtn).moveByOffset(100, 0).perform();

        WebElement rightSliderBtn = driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default'][2]"));
        action.clickAndHold(rightSliderBtn).moveByOffset(100, 0).perform();

        //Approach 2 : moving with Right flash on keyBoard
        for(int i = 1; i<=15; i++){
            action.clickAndHold(leftSliderBtn).keyDown(Keys.ARROW_RIGHT).perform();
        }
        action.clickAndHold(leftSliderBtn).keyUp(Keys.ARROW_RIGHT).click().perform();
    }
}
