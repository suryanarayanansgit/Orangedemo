package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login_page extends BasePage{


public Login_page(WebDriver driver){
	super(driver);
}

@FindBy(xpath="//input[@name='username']")
	WebElement user_name;

@FindBy(xpath="//input[@name='password']")
WebElement pass_word;

public void login(String username, String password)
{
	
user_name.sendKeys(username);
pass_word.sendKeys(password);



}



}