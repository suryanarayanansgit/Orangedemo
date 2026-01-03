package test;

import org.testng.annotations.Test;

import base.BaseTest;
import pageObject.Login_page;

public class TC001_LoginTest extends BaseTest {

	   @Test (groups= {"Master"})
	    public void validLoginTest() {
	        Login_page lp= new Login_page(driver);
	        lp.login(p.getProperty("username"),p.getProperty("password"));
	        
	    }
	    
	}

