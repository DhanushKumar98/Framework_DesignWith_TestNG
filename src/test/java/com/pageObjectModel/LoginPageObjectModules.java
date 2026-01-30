package com.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceElement.LoginPageProductStoreInterfaceElements;
import com.pageObjectManager.PageObjectManager;

public class LoginPageObjectModules extends BaseClass implements LoginPageProductStoreInterfaceElements{
	
	
	public LoginPageObjectModules() {
		PageFactory.initElements(getDriver(), this);
	}
	
	
	@FindBy(css = clickOnLoginFeature_css)
	private WebElement clickOnLoginFeature;
	
	@FindBy(css = usernameTextField_css)
	private WebElement usernameTextField;
	
	@FindBy(css = passwordTextField_css)
	private WebElement passwordTextField;
	
	@FindBy(xpath = clickOnLoginButton_xpath)
	private WebElement clickOnLoginButton;
	
	PageObjectManager pageObjectManager = new PageObjectManager();
	
	public void clickOnLoginFeature() {
		click(clickOnLoginFeature);
	}

	
	public void setUsername() {
		sendKeys(usernameTextField, pageObjectManager.getFileReaderManager().getDataProperty("username"));
	}
	
	public void setPassword() {
		sendKeys(passwordTextField, pageObjectManager.getFileReaderManager().getDataProperty("password"));
	}
	
	public void clickOnLoginButton() {
		click(clickOnLoginButton);
	}
	
	
	
	

}
