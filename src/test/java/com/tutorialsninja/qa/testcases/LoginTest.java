package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.AccountPage;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.LoginPage;
import com.tutorialsninja.qa.utils.Utilities;

public class LoginTest extends Base {
	
	LoginPage loginPage;
	
	public LoginTest() {
		super();
	}
	
	public WebDriver driver;
	
	
	@BeforeMethod
	public void setup() {
		//loadProperties() in Base class commented code
		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));	
		HomePage homePage = new HomePage(driver);
		/*homePage.clickOnMyAccountDropDown();
		loginPage = homePage.selectnLoginOption();*/ 
		//instead of above two line code 
		loginPage = homePage.navigateToLoginPage();
		//driver.findElement(By.xpath("//span[text()='My Account']")).click();
		//driver.findElement(By.linkText("Login")).click();
		
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	@DataProvider(name="validCredentialsSupply")
	public Object[][] supplyTestData() {
		
		Object[][] data  = Utilities.getTestDataFromExcel("Login");
		return data;
		
	}
	
	@Test(priority = 1, dataProvider="validCredentialsSupply")
	public void verifyLoginWithValidCredentials(String email, String passwod) {
		
		//driver.findElement(By.id("input-email")).sendKeys(prop.getProperty("validEmail"));
		//driver.findElement(By.id("input-email")).sendKeys(email);
		//driver.findElement(By.id("input-password")).sendKeys(passwod);
		//driver.findElement(By.xpath("//input[@value=\"Login\"]")).click();
		//LoginPage loginPage = new LoginPage(driver);
		/*loginPage.enterEmailAddress(email);
		loginPage.enterPassword(passwod);
		AccountPage accountPage = loginPage.clickOnLoginButton();*/
		
		AccountPage accountPage = loginPage.login(email, passwod);
		
		//AccountPage accountPage = new AccountPage(driver);
		Assert.assertTrue(accountPage.getDisplayStatusOFEditYourAccountInformationOptin(),"Edit your account not displayed");
	}
	
	@Test(priority = 2)
	public void verifyLoginWithValidEmailAndInvalidPassword() {

		/*
		 * driver.findElement(By.id("input-email")).sendKeys();
		 * driver.findElement(By.id("input-password")).sendKeys();
		 * driver.findElement(By.xpath("//input[@value=\"Login\"]")).click();
		 */
/*		loginPage.enterEmailAddress(prop.getProperty("validEmail"));
		loginPage.enterPassword(dataProp.getProperty("invalidPassword"));
		loginPage.clickOnLoginButton();*/
		
		loginPage.login(prop.getProperty("validEmail"), dataProp.getProperty("invalidPassword"));
		
		//String actualWarningMessage = driver.findElement(By.xpath("//div[contains(@class,'alert-dismissible')]")).getText();
		String actualWarningMessage = loginPage.retriveEmailPasswordNotMatchingWarningMessageText();
		String expectedWarningMessage = dataProp.getProperty("emailPasswordNoMatchWarning");
		Assert.assertTrue(actualWarningMessage.contains(expectedWarningMessage),"Expected Warning message is not displayed");
		
	}
	
	@Test(priority = 3)
	public void verifyLoginWithInvalidEmailAndValidPassword() {

		
		//LoginPage loginPage = new LoginPage(driver);
		/*loginPage.enterEmailAddress(dataProp.getProperty("invalidEmail"));
		loginPage.enterPassword(prop.getProperty("validPassword"));
		loginPage.clickOnLoginButton();*/
		loginPage.login(dataProp.getProperty("invalidEmail"), prop.getProperty("validPassword"));

		String actualWarningMessage = loginPage.retriveEmailPasswordNotMatchingWarningMessageText();
		String expectedWarningMessage = dataProp.getProperty("emailPasswordNoMatchWarning");
		Assert.assertTrue(actualWarningMessage.contains(expectedWarningMessage),"Expected Warning message is not displayed");
		
	}

	@Test(priority = 4)
	public void verifyLoginWithInvalidCredentials() {

		/*
		 * driver.findElement(By.id("input-email")).sendKeys(Utilities.
		 * generateEmailWithTimestamp());
		 * driver.findElement(By.id("input-password")).sendKeys(dataProp.getProperty(
		 * "invalidPassword"));
		 * driver.findElement(By.xpath("//input[@value=\"Login\"]")).click();
		 */
		
		//LoginPage loginPage = new LoginPage(driver);
		/*loginPage.enterEmailAddress(Utilities.generateEmailWithTimestamp());
		loginPage.enterPassword(prop.getProperty("validPassword"));
		loginPage.clickOnLoginButton();*/
		
		loginPage.login(Utilities.generateEmailWithTimestamp(), prop.getProperty("validPassword"));

//		String actualWarningMessage = driver.findElement(By.xpath("//div[contains(@class,'alert-dismissible')]")).getText();
		String actualWarningMessage = loginPage.retriveEmailPasswordNotMatchingWarningMessageText();
		String expectedWarningMessage = dataProp.getProperty("emailPasswordNoMatchWarning");
		Assert.assertTrue(actualWarningMessage.contains(expectedWarningMessage),"Expected Warning message is not displayed");
		
	}
	
	@Test(priority = 5)
	public void verifyLoginWithoutProvidingCredentials() {

		/*
		 * driver.findElement(By.id("input-email")).sendKeys("");
		 * driver.findElement(By.id("input-password")).sendKeys("");
		 * driver.findElement(By.xpath("//input[@value=\"Login\"]")).click();
		 */
		//LoginPage loginPage = new LoginPage(driver);
		loginPage.clickOnLoginButton();
		
//		String actualWarningMessage = driver.findElement(By.xpath("//div[contains(@class,'alert-dismissible')]")).getText();
		String actualWarningMessage = loginPage.retriveEmailPasswordNotMatchingWarningMessageText();
		String expectedWarningMessage = "Warning: No match for E-Mail Address and/or Password.";
		Assert.assertTrue(actualWarningMessage.contains(expectedWarningMessage),"Expected Warning message is not displayed");
		
	}
	
}
