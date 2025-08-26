package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v132.emulation.model.SensorMetadata;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	WebDriver driver;
	//Objects
	@FindBy(id="input-firstname")
	private WebElement firstNameField;
	
	@FindBy(id="input-lastname")
	private WebElement lastNameField;
	
	@FindBy(id="input-email")
	private WebElement emailAddressField;
	
	@FindBy(id="input-telephone")
	private WebElement telephoneField;
	
	@FindBy(id="input-password")
	private WebElement passwordField;
	
	@FindBy(id="input-confirm")
	private WebElement confirmPasswordField;
	
	@FindBy(name="agree")
	private WebElement privacyPolicyField;
	
	@FindBy(xpath="//input[@Value=\"Continue\"]")
	private WebElement continueButton;
	
	@FindBy(xpath="//input[@name='newsletter'][@value='1']")
	private WebElement yesNewsLetterOption;
	
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")
	private WebElement duplicateEmailAddressWarning;
	
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")
	private WebElement privacyPolicyWarning;
	
	@FindBy(xpath="//input[@id='input-firstname']/following::div")
	private WebElement firstNameWarning;
	
	@FindBy(xpath="//input[@id='input-lastname']/following::div")
	private WebElement lastNameWarning;
	
	@FindBy(xpath="//input[@id='input-email']/following::div")
	private WebElement emailAddressWarning;
	
	@FindBy(xpath="//input[@id='input-telephone']/following::div")
	private WebElement telephoneWarning;
	
	@FindBy(xpath="//input[@id='input-password']/following::div")
	private WebElement passwordWarning;
	
	public RegisterPage(WebDriver driver) {
		this.driver  = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	public void enterFirstName(String firstNameText) {
		firstNameField.sendKeys(firstNameText);
	}
	
	public void enterLastName(String lastNameText) {
		lastNameField.sendKeys(lastNameText);
	}
	
	public void enterEmailAddress(String emailText) {
		emailAddressField.sendKeys(emailText);
	}

	public void enterTelephoneNumber(String telephoneNumber) {
		telephoneField.sendKeys(telephoneNumber);
	}
	
	public void enterPassword(String passwordText) {
		passwordField.sendKeys(passwordText);
	}
	
	public void enterConfirmPassword(String confimPasswordText) {
		confirmPasswordField.sendKeys(confimPasswordText);
	}
	
	public void selectPrivacyPolicyField() {
		privacyPolicyField.click();
	}
	
	public AccountSuccessPage clickOnContinueButton() {
		continueButton.click();
		return new AccountSuccessPage(driver);
	}
	
	public void selectNewsLetterOption() {
		yesNewsLetterOption.click();
	}
	
	public AccountSuccessPage registerWithMandatoryFields(String firstNameText, String lastNameText,String emailText,String telephoneNumber,String passwordText,String confimPasswordText) { 
		firstNameField.sendKeys(firstNameText);
		lastNameField.sendKeys(lastNameText);
		emailAddressField.sendKeys(emailText);
		telephoneField.sendKeys(telephoneNumber);
		passwordField.sendKeys(passwordText);
		confirmPasswordField.sendKeys(confimPasswordText);
		privacyPolicyField.click();
		continueButton.click();
		return new AccountSuccessPage(driver);
	}
	
	public AccountSuccessPage registerWithMandatoryAllFields(String firstNameText, String lastNameText,String emailText,String telephoneNumber,String passwordText,String confimPasswordText) { 
		firstNameField.sendKeys(firstNameText);
		lastNameField.sendKeys(lastNameText);
		emailAddressField.sendKeys(emailText);
		telephoneField.sendKeys(telephoneNumber);
		passwordField.sendKeys(passwordText);
		confirmPasswordField.sendKeys(confimPasswordText);
		yesNewsLetterOption.click();
		privacyPolicyField.click();
		continueButton.click();
		return new AccountSuccessPage(driver);
	}
	
	public String retriveDuplicateEmailWarning() {
		String duplicateEmailAddressWarningText = duplicateEmailAddressWarning.getText();
		return duplicateEmailAddressWarningText;
	}
	
	public String retrivePrivacyPolicyWarning() {
		String privacyPolicyWarningText = privacyPolicyWarning.getText();
		return privacyPolicyWarningText;
	}
	
	public String retriveFirstNameWarning() {
		String firstNameWarningText = firstNameWarning.getText();
		return firstNameWarningText;
	}
	
	public String retriveLastNameWarning() {
		String lastNameWarningText = lastNameWarning.getText();
		return lastNameWarningText;
				
	}
	
	public String retriveEmailWarning() {
		String emailWarningText = emailAddressWarning.getText();
		return emailWarningText;
				
	}
	
	public String retriveTelephoneWarning() {
		String telephoneWarningText = telephoneWarning.getText();
		return telephoneWarningText;
	}
	
	public String retrivePasswordWarning() { 
		String passwordWarningText = passwordWarning.getText();
		return passwordWarningText;
	}
	
	public boolean displayStatusOfWarningMessage(String expectedPrivacyWarning,String expectedFirstNameWarning,String expectedLastNameWarning,String expectedEmailWarning, String expectedTelephoneWarning, String expectedPasswordWarning) {
		boolean privacyPolicyWarningStatus = privacyPolicyWarning.getText().contains(expectedPrivacyWarning);
		boolean firstNameWarningStatus = firstNameWarning.getText().contains(expectedFirstNameWarning);
		boolean lastNameWarningStatus = lastNameWarning.getText().contains(expectedLastNameWarning);
		boolean emailWarningStatus = emailAddressWarning.getText().contains(expectedEmailWarning);
		boolean telephoneWarningStatus = telephoneWarning.getText().contains(expectedTelephoneWarning);
		boolean passwordWarningStatus = passwordWarning.getText().contains(expectedPasswordWarning);
		return privacyPolicyWarningStatus && firstNameWarningStatus && lastNameWarningStatus && emailWarningStatus && telephoneWarningStatus && passwordWarningStatus;
	}
}
