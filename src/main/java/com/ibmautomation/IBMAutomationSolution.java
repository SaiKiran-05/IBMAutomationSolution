package com.ibmautomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IBMAutomationSolution {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(chromeOptions);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		driver.get("https://www.ibm.com/in-en");
		By hybridCloudMenuLocator = By.xpath("//c4d-megamenu-top-nav-menu[@menu-label=\"Hybrid Cloud\"]");
		WebElement hybridCloudMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(hybridCloudMenuLocator));
		SearchContext hybridCloudMenuShadow = hybridCloudMenu.getShadowRoot();
		By hybridCloudLinkLocator = By.cssSelector("a");
		WebElement hybridCloudMenuLink = hybridCloudMenuShadow.findElement(hybridCloudLinkLocator);
		hybridCloudMenuLink.click();
		By ITInfrastructureMenuLocator = By.xpath("//c4d-megamenu-category-heading[@title=\"IT infrastructure\"]");
		WebElement ITInfrastructureMenu = wait
				.until(ExpectedConditions.visibilityOfElementLocated(ITInfrastructureMenuLocator));
		ITInfrastructureMenu.click();
		driver.quit();

	}

}
