package test;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import base.Base;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchPage;
import utils.CommonUtils;

public class AddToCart extends Base {
    WebDriver driver;
    Properties prop;
    private static final Logger logger = LogManager.getLogger(AddToCart.class);

    HomePage homepage;
    SearchPage searchPage;
    ProductPage productPage;
    CartPage cartPage;

    @BeforeMethod
    public void setUp() {
        prop = CommonUtils.loadPropertiesFile();
        driver = openApplicationURLInTheBrowser();
        homepage = new HomePage(driver);
        searchPage = new SearchPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        closeBrowser(driver);
    }

    @DataProvider(name = "products")
    public Object[][] getProducts() {
        // Load properties inside the DataProvider
        Properties prop = CommonUtils.loadPropertiesFile();
        return new Object[][] {
            {prop.getProperty("existingProductOne")},
            {prop.getProperty("existingProductTwo")},
            {prop.getProperty("existingProductThree")}
        };
    }


    @Test(priority = 1, dataProvider = "products")
    public void verifyAddToCartFunctionality(String productName) throws InterruptedException {
        // Search for the product
        homepage.enterProductIntoSearchBoxField(productName);
        searchPage = homepage.clickOnSearchButton();

        // Select product
        productPage = searchPage.clickOnProductImage(productName);
        // Add to cart
        productPage.clickOnAddToCartButton();

        // Go to cart
        cartPage = productPage.clickOnAddToCartIcon();

        // Verification
        cartPage.isProductDisplayed();
        Thread.sleep(2000);

        logger.info("Product added: " + cartPage.getProductNameText());
        Thread.sleep(2000);

        cartPage.isTotalPriceDisplayed();
        System.out.println("Total Price: " + cartPage.getTotalPriceText());
        Thread.sleep(2000);
    }
}
