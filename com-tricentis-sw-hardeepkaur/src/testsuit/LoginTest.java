package testsuit;

import browserfactory.BaseTest;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;

public class LoginTest extends BaseTest {

    @Test
    public void userShouldNavigateToLoginPageSuccessfully() {
        // Click on the "Login" link
        driver.findElement(By.linkText("Log in")).click();

        // Verify the text "Welcome, Please Sign In!"
        String expectedText = "Welcome, Please Sign In!";
        String actualText = driver.findElement(By.xpath("//h1")).getText();

        Assert.assertEquals(actualText, expectedText, "Login page text not displayed!");
    }

    @Test
    public void userShouldLoginSuccessfullyWithValidCredentials() {
        // Click on the "Login" link
        driver.findElement(By.linkText("Log in")).click();

        // Enter valid username
        driver.findElement(By.id("Email")).sendKeys("hkaur90@gmail.com");

        // Enter valid password
        driver.findElement(By.id("Password")).sendKeys("example@123");

        // Click on the "Login" button
        driver.findElement(By.xpath("//button[contains(text(),'Log in')]")).click();

        // Verify the "Welcome to our store" text
        String expectedText = "Welcome to our store";
        String actualText = driver.findElement(By.xpath("//h2[contains(text(),'Welcome to our store')]")).getText();

        Assert.assertEquals(actualText, expectedText, "User login failed!");
    }

    @Test
    public void verifyTheErrorMessage() {
        // Click on the "Login" link
        driver.findElement(By.linkText("Log in")).click();

        // Enter invalid username
        driver.findElement(By.id("Email")).sendKeys("invalid@example.com");

        // Enter invalid password
        driver.findElement(By.id("Password")).sendKeys("wrongpassword");

        // Click on the "Login" button
        driver.findElement(By.xpath("//button[contains(text(),'Log in')]")).click();

        // Verify the error message
        String expectedErrorMessage =
                "Login was unsuccessful. Please correct the errors and try again.";

        String actualErrorMessage = driver.findElement(
                By.xpath("//div[@class='message-error validation-summary-errors']/span")
        ).getText();

        Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "Error message mismatch!");
    }
}