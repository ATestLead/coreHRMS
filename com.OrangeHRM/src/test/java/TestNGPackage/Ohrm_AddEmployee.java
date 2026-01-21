package TestNGPackage;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.annotations.BeforeClass;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class Ohrm_AddEmployee {
	Page driver;
	Browser browser; 
  @Test
  public void addEmployee() throws InterruptedException {
	  driver.navigate("http://localhost:81/orangehrm/orangehrm-5.8/web/index.php/admin/viewSystemUsers");
	  //verify the title
	  String title = driver.title(); // OrangeHRM 
      System.out.println(title);
      
      //verify title
      Assert.assertEquals(title, "OrangeHRM");
      
    		  //Identify username
    		  driver.locator("[name= 'username']").fill("Admin");
               //password
      driver.locator("[name= 'password']").fill("Delete@9999");
      //Login button
      driver.locator("[type= 'submit']").click();
      // Click on PIM
	   driver.locator("xpath =//span[normalize-space()='PIM']").click();
	   System.out.println("Click on PIM");
	   
	   // Add Employee - Rahul, Sharma, Orahu
	   driver.locator("xpath = //button[normalize-space()='Add']").click();
	   System.out.println("Click on Add");
	   Thread.sleep(2000);
	   // employee first name, middle name, lastname
	   driver.locator("[name= 'firstName']").fill("Rosy");
	   driver.locator("[name= 'middleName']").fill("Curl");
	   driver.locator("[name= 'lastName']").fill("K");
	   
	   // Verify Employee id
	   
	   String EmpId = driver.locator("xpath=//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']").textContent(); // emp id 
       System.out.println(EmpId);
       
    //verify emp id
       // Assert.assertEquals(EmpId,  "0003");
       
       driver.locator("xpath= //button[normalize-space()='Save']").click();
       
       System.out.println("Successfully EmpId is created");
       
       
       
       
	   
	   
	
	  
  }
  @BeforeClass
  public void beforeClass() {
	  Playwright playwright= Playwright.create();
	  Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
	  driver = browser.newPage();
  }

  @AfterClass
  public void afterClass() {
	  
	  driver.close();
  }
  

}
