package base;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import pages.AccountLogout;
import pages.AccountPage;
import pages.AccountSuccessPage;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.NewsLettersPage;
import pages.ProductPage;
import pages.RegisterPage;
import pages.SearchPage;
import utils.CommonUtils;
import utils.MyXLSReader;


public class Base {
	
	public WebDriver driver;
	public Properties prop;
	public HomePage homepage;
	public RegisterPage registerPage;
	public AccountSuccessPage accountSuccessPage;
	public AccountPage accountPage;
	public NewsLettersPage newsLetterPage;
	
	public LoginPage loginPage;
	
	public SearchPage searchPage;
	public AccountLogout accountLogoutPage;
	public ProductPage productPage;
	public CartPage cartPage;
	public MyXLSReader myXLSReader;
	
	public WebDriver openApplicationURLInTheBrowser() {
		
		prop = CommonUtils.loadPropertiesFile();
		//myXLSReader=new MyXLSReader("\\src\\test\\resources\\ProjectData.xlsx");
		//String browserName=myXLSReader.getCellData("DataSheet", 2, 11);
		String browserName = prop.getProperty("browserName");
	
		
		if(browserName.equals("chrome")) {
			driver = new ChromeDriver();
		}else if(browserName.equals("firefox")) {
			driver = new FirefoxDriver();
		}else if(browserName.equals("edge")) {
			driver = new EdgeDriver();
		}else if(browserName.equals("safari")) {
			driver = new SafariDriver();
		}
	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get(prop.getProperty("url"));
		
		return driver;
		
	}
	
	public void closeBrowser(WebDriver driver) {
		
		if(driver!=null) {
			driver.quit();
		}
		
	}

}
