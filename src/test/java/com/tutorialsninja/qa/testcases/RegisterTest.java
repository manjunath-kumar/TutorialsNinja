package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.AccountSuccessPage;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.RegisterPage;
import com.tutorialsninja.qa.utils.Utilities;

public class RegisterTest extends Base {
	
	RegisterPage registerPage;
	AccountSuccessPage accountSuccessPage;
	
	public RegisterTest() {
		super();
	}
	
	public WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));
		/*
		 * driver.findElement(By.xpath("//span[text()='My Account']")).click();
		 * driver.findElement(By.linkText("Register")).click();
		 */
		HomePage homePage = new HomePage(driver);
		/*homePage.clickOnMyAccountDropDown();
		registerPage = homePage.selectRegisterOption();*/
		registerPage = homePage.navigateToRegisterPage();
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	@Test(priority=1)
	public void verifyRegisteringAccountWithMandatoryFields() {
		
		/*driver.findElement(By.id("input-firstname")).sendKeys(dataProp.getProperty("firstName"));
		driver.findElement(By.id("input-lastname")).sendKeys(dataProp.getProperty("lastName"));
		driver.findElement(By.id("input-email")).sendKeys(Utilities.generateEmailWithTimestamp());
		driver.findElement(By.id("input-telephone")).sendKeys(dataProp.getProperty("phoneNumber"));
		driver.findElement(By.id("input-password")).sendKeys(prop.getProperty("validPassword"));
		driver.findElement(By.id("input-confirm")).sendKeys(prop.getProperty("validPassword"));
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@Value=\"Continue\"]")).click();*/
		
		//RegisterPage registerPage  = new RegisterPage(driver);
		/*registerPage.enterFirstName(dataProp.getProperty("firstName"));
		registerPage.enterLastName(dataProp.getProperty("lastName"));
		registerPage.enterEmailAddress(Utilities.generateEmailWithTimestamp());
		registerPage.enterTelephoneNumber(dataProp.getProperty("phoneNumber"));
		registerPage.enterPassword(prop.getProperty("validPassword"));
		registerPage.enterConfirmPassword(prop.getProperty("validPassword"));
		registerPage.selectPrivacyPolicyField();
		AccountSuccessPage accountSuccessPage = registerPage.clickOnContinueButton();*/
		
		AccountSuccessPage accountSuccessPage = registerPage.registerWithMandatoryFields(dataProp.getProperty("firstName"), dataProp.getProperty("lastName"), Utilities.generateEmailWithTimestamp(), dataProp.getProperty("phoneNumber"), prop.getProperty("validPassword"), prop.getProperty("validPassword"));
		//AccountSuccessPage accountSuccessPage = new AccountSuccessPage(driver);
		String actualMessage = accountSuccessPage.retriveAccountSuccessPageHeading();
		String expectedMessage = dataProp.getProperty("accoutSuccesfulHeading");
		Assert.assertTrue(actualMessage.contains(expectedMessage),"Account created not found");
		
	}
	
	@Test(priority = 2)
	public void verifyRegisteringAccountWithAllFields() {
		
		//RegisterPage registerPage  = new RegisterPage(driver);
		/*registerPage.enterFirstName(dataProp.getProperty("firstName"));
		registerPage.enterLastName(dataProp.getProperty("lastName"));
		registerPage.enterEmailAddress(Utilities.generateEmailWithTimestamp());
		registerPage.enterTelephoneNumber(dataProp.getProperty("phoneNumber"));
		registerPage.enterPassword(prop.getProperty("validPassword"));
		registerPage.enterConfirmPassword(prop.getProperty("validPassword"));
		registerPage.selectNewsLetterOption();
		registerPage.selectPrivacyPolicyField();
		accountSuccessPage = registerPage.clickOnContinueButton();*/
		
		AccountSuccessPage accountSuccessPage = registerPage.registerWithMandatoryAllFields(dataProp.getProperty("firstName"), dataProp.getProperty("lastName"), Utilities.generateEmailWithTimestamp(), dataProp.getProperty("phoneNumber"), prop.getProperty("validPassword"), prop.getProperty("validPassword"));
		//AccountSuccessPage accountSuccessPage = new AccountSuccessPage(driver);
		String actualMessage = accountSuccessPage.retriveAccountSuccessPageHeading();
		String expectedMessage = dataProp.getProperty("accoutSuccesfulHeading");
		Assert.assertTrue(actualMessage.contains(expectedMessage),"Account created not found");
		
	}
	
	@Test(priority = 3)
	public void verifyRegisteringAccountWithExistingEmail() {
		
		//RegisterPage registerPage  = new RegisterPage(driver);
		/*registerPage.enterFirstName(dataProp.getProperty("firstName"));
		registerPage.enterLastName(dataProp.getProperty("lastName"));
		registerPage.enterEmailAddress(prop.getProperty("validEmail"));
		registerPage.enterTelephoneNumber(dataProp.getProperty("phoneNumber"));
		registerPage.enterPassword(prop.getProperty("validPassword"));
		registerPage.enterConfirmPassword(prop.getProperty("validPassword"));
		registerPage.selectNewsLetterOption();
		registerPage.selectPrivacyPolicyField();
		registerPage.clickOnContinueButton();*/
		
		AccountSuccessPage accountSuccessPage = registerPage.registerWithMandatoryAllFields(dataProp.getProperty("firstName"), dataProp.getProperty("lastName"),prop.getProperty("validEmail"), dataProp.getProperty("phoneNumber"), prop.getProperty("validPassword"), prop.getProperty("validPassword"));
		String actualMessage = registerPage.retriveDuplicateEmailWarning();
		String expectedMessage = dataProp.getProperty("eMailAlreadyExistWarning");
		Assert.assertTrue(actualMessage.contains(expectedMessage),"Email Address is not registerd");
		
	}
	
	@Test(priority = 4)
	public void verifyRegisteringAccountWithoutFillingAnyDetails() {
		
		//RegisterPage registerPage = new RegisterPage(driver);
		registerPage.clickOnContinueButton();
		
		/*String actualPrivacyPolicyWarning = registerPage.retrivePrivacyPolicyWarning();
		String expectedPolicyWarning = dataProp.getProperty("mustAgreeWarning");
		Assert.assertTrue(actualPrivacyPolicyWarning.contains(expectedPolicyWarning),"Privacy policy message not displayed");
		*/
		/*Assert.assertTrue(registerPage.retrivePrivacyPolicyWarning().contains(dataProp.getProperty("mustAgreeWarning")),"Privacy policy message not displayed");
		Assert.assertTrue(registerPage.retriveFirstNameWarning().contains(dataProp.getProperty("firstNameWarning")),"First Name Warning message not displayed");
		Assert.assertTrue(registerPage.retriveLastNameWarning().contains(dataProp.getProperty("lastNameWarning")),"Last Name Warning message not displayed");
		Assert.assertTrue(registerPage.retriveEmailWarning().contains(dataProp.getProperty("eMailWaring")),"Email Warning message not displayed");
		Assert.assertTrue(registerPage.retriveTelephoneWarning().contains(dataProp.getProperty("telephoneWarning")),"Telephone Warning message not displayed");
		Assert.assertTrue(registerPage.retrivePasswordWarning().contains(dataProp.getProperty("passwordWarning")),"Password Warning message not displayed");
		*/

		Assert.assertTrue(registerPage.displayStatusOfWarningMessage(dataProp.getProperty("mustAgreeWarning"), dataProp.getProperty("firstNameWarning"), dataProp.getProperty("lastNameWarning"),dataProp.getProperty("eMailWaring"), dataProp.getProperty("telephoneWarning"), dataProp.getProperty("passwordWarning")));
		
		/*String actualFirstNameWarning = registerPage.retriveFirstNameWarning();
		String expectedFirstNameWarning = dataProp.getProperty("firstNameWarning");
		Assert.assertTrue(actualFirstNameWarning.contains(expectedFirstNameWarning),"First Name Warning message not displayed");
		
		String actualLastNameWarning = registerPage.retriveLastNameWarning();
		String expectedLastNameWarning = dataProp.getProperty("lastNameWarning");
		Assert.assertTrue(actualLastNameWarning.contains(expectedLastNameWarning),"Last Name Warning message not displayed");
		
		String actualEmailWarning = registerPage.retriveEmailWarning();
		String expectedEmailWarning = dataProp.getProperty("eMailWaring");
		Assert.assertTrue(actualEmailWarning.contains(expectedEmailWarning),"Email Warning message not displayed");
		
		String actualTelephoneWarning = registerPage.retriveTelephoneWarning();
		String expectedTelephoneWarning = dataProp.getProperty("telephoneWarning");
		Assert.assertTrue(actualTelephoneWarning.contains(expectedTelephoneWarning),"Telephone Warning message not displayed");
		
		String actualPasswordWarning = registerPage.retrivePasswordWarning();
		String expectedPasswordWarning = dataProp.getProperty("passwordWarning");
		Assert.assertTrue(actualPasswordWarning.contains(expectedPasswordWarning),"Password Warning message not displayed");*/
		
	}
}
