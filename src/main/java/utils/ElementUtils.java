package utils;

import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementUtils {
	
	WebDriver driver;
	
	public ElementUtils(WebDriver driver) {
		this.driver = driver;
	}
	
	public String getTextFromElement(WebElement element) {
		String text = "";
		if(isElementDisplayed(element)) {
			text = element.getText();
		}
		return text;
	}
	
	public boolean isElementInSelectedState(WebElement element) {
		boolean b = false;
		if(isElementDisplayed(element)) {
			b = element.isSelected();
		}
		return b;
	}
	//third sendkeys enabled and displayed, perform operation clear first and send keys where string text is passing texts
	public void enterTextIntoTheElement(WebElement element,String text) {
		if(isElementDisplayed(element) && isElementInEnabledState(element)) {
			element.clear();
			element.sendKeys(text);
		}
	}
	//first homepage added this,if we use directly element.click nouse
	public void clickOnElement(WebElement element) {
		if(isElementDisplayed(element) && isElementInEnabledState(element)) {
			element.click();
		}
	}
	
	public boolean isElementInEnabledState(WebElement element) {
		
		boolean b = false;
		
		if(isElementDisplayed(element)) {
			b = element.isEnabled();
		}
		
		return b;
		
	}
	// 2nd ,if for example wen myaccountdropmenu clicked but element is not there program stops inorder to overcome exception trycatch
	public boolean isElementDisplayed(WebElement element) {
		
		boolean b = false;
		
		try {
			b = element.isDisplayed();
		}catch(NoSuchElementException e) {
			b = false;
		}
		
		return b;
		
	}

}
