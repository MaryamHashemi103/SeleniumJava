package CheckBox_Radiobtn_Alert_AuthenticationPoump;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class RadioBtn {
    static void main() {
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://demoqa.com/");
        driver.manage().window().maximize();
        driver.findElement(By.cssSelector("a[href='/elements']")).click();
        driver.findElement(By.xpath("//a[@class='router-link' and @href='/radio-button']")).click();
        driver.findElement(By.cssSelector("input#yesRadio")).click();
        boolean yesSelect = driver.findElement(By.cssSelector("input#yesRadio")).isSelected();
        System.out.println(yesSelect);
        if(yesSelect){
            System.out.println("Message is displayed: "+ driver.findElement(By.xpath("//p[text()='You have selected ']")).getText());
        }
        else System.out.println("Message is not displayed");

        //error
        driver.findElement(By.cssSelector("input#impressiveRadio")).click();
        boolean yesSelect2 = driver.findElement(By.cssSelector("input#yesRadio")).isSelected();
        System.out.println(yesSelect);

        //error
        boolean noSelect = driver.findElement(By.xpath("//div[@class='col-auto form-check'][3]")).isEnabled();
        System.out.println(noSelect);

    }
}
