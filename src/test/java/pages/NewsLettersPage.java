package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ElementUtils;

public class NewsLettersPage {
	
	
WebDriver driver;
ElementUtils elementUtils;
	
	public NewsLettersPage(WebDriver driver) {
		this.driver=driver;
		
		elementUtils=new ElementUtils(driver);
		PageFactory.initElements(driver, this);
	}
	
 @FindBy(xpath="//*[@id=\"content\"]/form/fieldset/div/div/label[1]/input")
 WebElement yesNewsLetterOption;
 
 public boolean isYesNewsLetterOption() {
	 return elementUtils.isElementInSelectedState(yesNewsLetterOption);
	 
	 //return yesNewsLetterOption.isSelected();
	 
 }
 @FindBy(xpath="//*[@id=\"content\"]/form/fieldset/div/div/label[2]/input")
 WebElement noNewsLetterOption;
 
 public boolean isNoNewsLetterOption() {
	 return elementUtils.isElementInSelectedState(noNewsLetterOption);
	 //return noNewsLetterOption.isSelected();
	 
 }
 }
