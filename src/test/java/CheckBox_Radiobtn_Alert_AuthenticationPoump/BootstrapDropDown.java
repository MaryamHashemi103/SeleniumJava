package CheckBox_Radiobtn_Alert_AuthenticationPoump;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class BootstrapDropDown {
    static void main() {
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.playwrightautomation.com/practice.html?utm_source=chatgpt.com");
        driver.findElement(By.xpath("//div[@aria-controls='bd-job-title-menu']")).click();
    }
}
