package com.ecommerce.basetest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ecommerce.browserfactory.BrowserManager;
import com.ecommerce.pageobjects.AuthenticationPage;

public class BaseTest {
private WebDriver driver;
protected AuthenticationPage ap;
@BeforeMethod
public void percondition() {
	BrowserManager manager = new BrowserManager();
	driver = manager.browserInit("CHROME");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().deleteAllCookies();
	driver.get("http://www.automationpractice.pl/index.php");
	ap = new AuthenticationPage(driver);
}
@AfterMethod
public void postCondition() {
	driver.quit();
}
}
