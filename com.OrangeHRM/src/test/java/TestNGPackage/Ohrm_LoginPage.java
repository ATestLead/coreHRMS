package TestNGPackage;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.annotations.BeforeClass;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class Ohrm_LoginPage {
	Page driver;
	Browser browser; 
	
  @Test
  public void verifyWelcomePage() {
	  driver.navigate("http://localhost:81/orangehrm/orangehrm-5.8/web/index.php/admin/viewSystemUsers");
	  //verify the title
	  String title = driver.title(); // OrangeHRM - New Level of HR Management
      System.out.println(title);
      
      //verify title
      Assert.assertEquals(title, "OrangeHRM");
      
    		  //Identify username
    		  driver.locator("[name= 'username']").fill("Admin");
               //password
      driver.locator("[name= 'password']").fill("Delete@9999");
      //Login button
      driver.locator("[type= 'submit']").click();
      
      //welcome page
      String Text = driver.locator("xpath=//div[@class='oxd-topbar-header-title']").textContent(); // welcome Admin
        System.out.println(Text);
        
     //verify welcome Admin
        Assert.assertEquals(Text,  "AdminUser Management");
        
  }
      
      
  @BeforeClass
  public void beforeClass() {
	  Playwright playwright= Playwright.create();
	  browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
	  driver = browser.newPage();
  }

  @AfterClass
  public void afterClass() {
	  
	  driver.close();
  }
  

}
