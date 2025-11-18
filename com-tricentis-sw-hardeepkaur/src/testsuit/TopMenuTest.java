package testsuit;


import browserfactory.BaseTest;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;

public class TopMenuTest extends BaseTest {

    @Test
    public void userShouldNavigateToComputerPageSuccessfully() {
        // Click on the "COMPUTERS" Tab
        driver.findElement(By.linkText("Computers")).click();

        // Verify the text "Computers"
        String expectedText = "Computers";
        String actualText = driver.findElement(By.xpath("//h1")).getText();

        Assert.assertEquals(actualText, expectedText, "Not navigated to Computers page!");
    }

    @Test
    public void userShouldNavigateToElectronicsPageSuccessfully() {
        // Click on the "ELECTRONICS" Tab
        driver.findElement(By.linkText("Electronics")).click();

        // Verify the text "Electronics"
        String expectedText = "Electronics";
        String actualText = driver.findElement(By.xpath("//h1")).getText();

        Assert.assertEquals(actualText, expectedText, "Not navigated to Electronics page!");
    }

    @Test
    public void userShouldNavigateToApparelAndShoesPageSuccessfully() {
        // Click on the "APPAREL & SHOES" Tab
        driver.findElement(By.linkText("Apparel & Shoes")).click();

        // Verify the text "Apparel & Shoes"
        String expectedText = "Apparel & Shoes";
        String actualText = driver.findElement(By.xpath("//h1")).getText();

        Assert.assertEquals(actualText, expectedText, "Not navigated to Apparel & Shoes page!");
    }

    @Test
    public void userShouldNavigateToDigitalDownloadsPageSuccessfully() {
        // Click on the "DIGITAL DOWNLOADS" Tab
        driver.findElement(By.linkText("Digital downloads")).click();

        // Verify the text "Digital downloads"
        String expectedText = "Digital downloads";
        String actualText = driver.findElement(By.xpath("//h1")).getText();

        Assert.assertEquals(actualText, expectedText, "Not navigated to Digital downloads page!");
    }

    @Test
    public void userShouldNavigateToBooksPageSuccessfully() {
        // Click on the "BOOKS" Tab
        driver.findElement(By.linkText("Books")).click();

        // Verify the text "Books"
        String expectedText = "Books";
        String actualText = driver.findElement(By.xpath("//h1")).getText();

        Assert.assertEquals(actualText, expectedText, "Not navigated to Books page!");
    }

    @Test
    public void userShouldNavigateToJewelryPageSuccessfully() {
        // Click on the "JEWELRY" Tab
        driver.findElement(By.linkText("Jewelry")).click();

        // Verify the text "Jewelry"
        String expectedText = "Jewelry";
        String actualText = driver.findElement(By.xpath("//h1")).getText();

        Assert.assertEquals(actualText, expectedText, "Not navigated to Jewelry page!");
    }

    @Test
    public void userShouldNavigateToGiftCardsPageSuccessfully() {
        // Click on the "GIFT CARDS" Tab
        driver.findElement(By.linkText("Gift Cards")).click();

        // Verify the text "Gift Cards"
        String expectedText = "Gift Cards";
        String actualText = driver.findElement(By.xpath("//h1")).getText();

        Assert.assertEquals(actualText, expectedText, "Not navigated to Gift Cards page!");
    }
}