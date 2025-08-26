package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.SearchPage;

public class SearchTest extends Base {
	
	HomePage homePage;
	SearchPage searchPage;
	
	public SearchTest() { 
		super();
	}
	public WebDriver driver;
	
	@BeforeTest
	public void setup() {
		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));
		homePage = new HomePage(driver);

	}
	
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	
	@Test(priority = 1)
	public void verifySearchWithValidProduct() {
		//HomePage homePage = new HomePage(driver);
/*		driver.findElement(By.name("search")).sendKeys(dataProp.getProperty("validProduct"));
		driver.findElement(By.xpath("//div[@id='search']/descendant::button")).click();
	*/
		/*homePage.enterProductIntoSearchBoxField(dataProp.getProperty("validProduct"));
		searchPage = homePage.clickOnSearchButton();*/
		searchPage = homePage.searchForAProduct(dataProp.getProperty("validProduct"));
		//SearchPage searchPage = new SearchPage(driver);
		
		Assert.assertTrue(searchPage.displayStatusOfHPProduct(),"Valid Product is not dispalyed");
	}
	
	@Test(priority = 2)
	public void verifySearchWithInValidProduct() {
		//HomePage homePage = new HomePage(driver);
	/*	homePage.enterProductIntoSearchBoxField(dataProp.getProperty("inValidProduct"));
		searchPage = homePage.clickOnSearchButton(); */
		searchPage = homePage.searchForAProduct(dataProp.getProperty("inValidProduct1"));

	//	SearchPage searchPage = new SearchPage(driver);
		String actualSearchMessage = searchPage.retriveNoProductMessage();
		String expectedSearchMessage = dataProp.getProperty("inValidProduct");
		Assert.assertTrue(actualSearchMessage.contains(expectedSearchMessage), "There is no product that matches the search criteria is Not displayed.");

	}
	
	@Test(priority = 3, dependsOnMethods = { "verifySearchWithValidProduct","verifySearchWithInValidProduct"})
	public void verifySearchWithoutAnyProduct() {
		//HomePage homePage = new HomePage(driver);
		searchPage = homePage.clickOnSearchButton();

		//SearchPage searchPage = new SearchPage(driver);
		String actualSearchMessage = searchPage.retriveNoProductMessage();
		String expectedSearchMessage = dataProp.getProperty("NoProductTextInSearhResult");
		Assert.assertTrue(actualSearchMessage.contains(expectedSearchMessage), "There is no product that matches the search criteria is Not displayed.");
	}
}

