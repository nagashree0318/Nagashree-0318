package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AuthenticationPage {
private WebDriver driver;
final private By emailTf = By.id("email");
final private By pswTf = By.id("passwd");
final private By signInBtn = By.id("SubmitLogin");

public AuthenticationPage(WebDriver driver) {
this.driver = driver;
}
public void enteremailvalue(String emailValue) {
	driver.findElement(emailTf).sendKeys(emailValue);
}
public void enterpswvalue(String pswdValue) {
	driver.findElement(pswTf).sendKeys(pswdValue);
}
public void clicksignInBtn() {
	driver.findElement(signInBtn).click();
}
public void doLogin(String emailValue, String pswdValue) {
	driver.findElement(emailTf).sendKeys(emailValue);
	driver.findElement(pswTf).sendKeys(pswdValue);
	driver.findElement(signInBtn).click();
}
}
