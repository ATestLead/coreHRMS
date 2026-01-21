package TestNGPackage;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class NewTest1 {

	Page driver;

	@Test
	public void verifyTitleOfWebpage() {

		// Navigate teh app url

		driver.navigate("http://127.0.0.1/orangehrm-2.5.0.2/login.php");

		// ----------------------------------------operation code
		// Get the title

		String title = driver.title();

		// print the title

		System.out.println("Title of the webpage : " + title);//

		Assert.assertEquals(title, "OrangeHRM - New Level of HR Management"); //

		driver.locator("[name='txtUserName']").fill("Admin");
		driver.locator("[name='txtPassword']").fill("Admin");
		driver.locator("[name='Submit']").click();

		// ********************Verify Welcome page***********************

		Locator welcomeText = driver.locator("xpath=/html/body/div[3]/ul/li[1]");
		String text = welcomeText.textContent().trim();
		System.out.println(text);

		if (text.equals("Welcome selenium")) {
			System.out.println("Welcome page verified successfully");
		} else {
			System.out.println("Welcome page not verified successfully");
		}

		// Logout
		driver.locator("xpath=/html/body/div[3]/ul/li[3]/a").click();

	}

	@BeforeClass
	public void openBrowser() {

		// Start the playwright engine

		Playwright playwright = Playwright.create();

		// Open teh firefox browser

		Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));

		// Open the new page(Tab)in firefox browser

		driver = browser.newPage();

	}

	@AfterClass
	public void closeBrowser() {

		driver.close();
	}

}
