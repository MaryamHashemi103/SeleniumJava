package ToolBoxApp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class RegisterationTc02 {
    static void main() {
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();


        driver.findElement(By.linkText("Sign in")).click();
        driver.findElement(By.xpath("//a[text()='Register your account']")).click();
        driver.findElement(By.xpath("//button[@data-test='register-submit']")).click();
        boolean firstNameErrorMes = driver.findElement(By.xpath("//div[contains(text(), 'First name is required')]")).isDisplayed();
        if(firstNameErrorMes) System.out.println("+ First name error message is displayed: "+ driver.findElement(By.xpath("//div[contains(text(), 'First name is required')]")).getText());
        else System.out.println("- First name error message is not displayed");

        boolean lastNameErrorMes = driver.findElement(By.xpath("//div[contains(text(), ' Last name is required ')]")).isDisplayed();
        if(firstNameErrorMes) System.out.println("+ Last name error message is displayed: "+ driver.findElement(By.xpath("//div[contains(text(), ' Last name is required ')]")).getText());
        else System.out.println("- Last name error message is not displayed");

        boolean dobErrorMes = driver.findElement(By.xpath("//div[@id='dob-error']")).isDisplayed();
        if(firstNameErrorMes) System.out.println("+ Date of birth error message is displayed: "+  driver.findElement(By.xpath("//div[@id='dob-error']")).getText());
        else System.out.println("- Date of birth error message is not displayed");

        boolean countryErrorMes = driver.findElement(By.xpath("//div[contains(text(), ' Country is required ')]")).isDisplayed();
        if(firstNameErrorMes) System.out.println("+ Country error message is displayed: "+  driver.findElement(By.xpath("//div[contains(text(), ' Country is required ')]")).getText());
        else System.out.println("- Country error message is not displayed");

        boolean postalCodeErrorMes = driver.findElement(By.xpath("//div[contains(text(), 'Postcode is required')]")).isDisplayed();
        if(firstNameErrorMes) System.out.println("+ Postal code error message is displayed: "+driver.findElement(By.xpath("//div[contains(text(), 'Postcode is required')]")).getText());
        else System.out.println("- Postal code error message is not displayed");

        boolean houseNumberErrorMes = driver.findElement(By.xpath("//div[contains(text(), 'Postcode is required')]")).isDisplayed();
        if(firstNameErrorMes) System.out.println("+ House number error message is displayed: "+ driver.findElement(By.xpath("//div[contains(text(), 'Postcode is required')]")).getText());
        else System.out.println("- House number error message is not displayed");

        boolean streetErrorMes = driver.findElement(By.xpath("//div[contains(text(), ' Street is required ')]")).isDisplayed();
        if(streetErrorMes) System.out.println("+ Street error message is displayed: "+  driver.findElement(By.xpath("//div[contains(text(), ' Street is required ')]")).getText());
        else System.out.println("- Street error message is not displayed");

        boolean cityErrorMes = driver.findElement(By.xpath("//div[contains(text(), ' City is required ')]")).isDisplayed();
        if(streetErrorMes) System.out.println("+ City error message is displayed: "+ driver.findElement(By.xpath("//div[contains(text(), ' City is required ')]")).getText());
        else System.out.println("- City error message is not displayed");

        boolean stateErrorMes = driver.findElement(By.xpath("//div[contains(text(), ' State is required ')]")).isDisplayed();
        if(streetErrorMes) System.out.println("+ State error message is displayed: "+ driver.findElement(By.xpath("//div[contains(text(), ' State is required ')]")).getText());
        else System.out.println("- State error message is not displayed");

        boolean phoneErrorMes = driver.findElement(By.xpath("//div[contains(text(), ' Phone is required. ')]")).isDisplayed();
        if(streetErrorMes) System.out.println("+ Phone error message is displayed: "+ driver.findElement(By.xpath("//div[contains(text(), ' Phone is required. ')]")).getText());
        else System.out.println("- Phone error message is not displayed");

        boolean emailAddressErrorMes = driver.findElement(By.xpath("//div[contains(text(), ' Email is required ')]")).isDisplayed();
        if(streetErrorMes) System.out.println("+ Email address error message is displayed: "+ driver.findElement(By.xpath("//div[contains(text(), ' Email is required ')]")).getText());
        else System.out.println("- Email address error message is not displayed");

        boolean passwordErrorMes = driver.findElement(By.xpath("//div[@id='password-error']")).isDisplayed();
        if(streetErrorMes) System.out.println("+ Password error message is displayed: "+ driver.findElement(By.xpath("//div[@id='password-error']")).getText());
        else System.out.println("- Password error message is not displayed");

        driver.quit();

    }
        }

