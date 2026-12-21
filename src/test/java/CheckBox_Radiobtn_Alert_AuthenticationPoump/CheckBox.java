package CheckBox_Radiobtn_Alert_AuthenticationPoump;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;
import java.util.List;

public class CheckBox {
    static void main() {
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demoqa.com/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//a[@href='/elements']")).click();
        driver.findElement(By.xpath("//a[@class='router-link' and @href='/checkbox']")).click();
        driver.findElement(By.cssSelector("span.rc-tree-checkbox")).click();

        boolean homeSelect = driver.findElement(By.xpath("//span[@aria-label='Select Home']")).isSelected();
        System.out.println(homeSelect);
        if(homeSelect){
            System.out.println("Message is displayed: "+driver.findElement(By.cssSelector("div#result")).getText());
        }
        else System.out.println("Message is not displayed");

        driver.findElement(By.xpath("//span[@class='rc-tree-switcher rc-tree-switcher_close']")).click();
        driver.findElement(By.cssSelector("span.rc-tree-checkbox")).click();
        List<WebElement> elements = driver.findElements(By.xpath("//span[@role='checkbox']"));
        for(int i=1; i<=2; i++){
            elements.get(i).click();
        }
        driver.findElement(By.xpath("//span[@aria-label='Select Desktop']")).click();
        driver.findElement(By.xpath("//span[@aria-label='Select Desktop']/preceding-sibling::span[1]")).click();
        driver.findElement(By.xpath("//span[@aria-label='Select Commands']")).click();

        driver.quit();


    }
}
