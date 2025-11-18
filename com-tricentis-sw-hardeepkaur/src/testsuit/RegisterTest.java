package testsuit;

import browserfactory.BaseTest;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;

public class RegisterTest extends BaseTest {


    @Test
    public void userShouldNavigateToRegisterPageSuccessfully() {
        // 1) Click on the 'Register' link
        driver.findElement(By.linkText("Register")).click();

        // 2) Verify the text "Register"
        String expectedText = "Register";
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals(actualText, expectedText, "Register page not displayed!");
    }

    @Test
    public void userShouldRegisterAccountSuccessfully() {
        // 1) Click on the 'Register' link
        driver.findElement(By.linkText("Register")).click();

        // 2) Select gender radio button (male example)
        driver.findElement(By.id("gender-male")).click();

        // 3) Enter First name
        driver.findElement(By.id("FirstName")).sendKeys("John");

        // 4) Enter Last name
        driver.findElement(By.id("LastName")).sendKeys("Doe");

        // 5) Enter Email address (must be unique for each test)
        String email = "john" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);

        // 6) Enter Password
        driver.findElement(By.id("Password")).sendKeys("Password123");

        // 7) Enter Confirm Password
        driver.findElement(By.id("ConfirmPassword")).sendKeys("Password123");

        // 8) Click on the 'Register' button
        driver.findElement(By.id("register-button")).click();

        // 9) Verify the text 'Your registration completed'
        String expectedMessage = "Your registration completed";
        String actualMessage = driver.findElement(By.xpath("//div[@class='result']")).getText();
        Assert.assertEquals(actualMessage, expectedMessage, "Registration not successful!");
    }
}