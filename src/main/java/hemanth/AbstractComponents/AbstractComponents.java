package hemanth.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponents {

	WebDriver driver;
	WebDriverWait wait;

	public AbstractComponents(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	}

	public void AttributeToBe(By Ele, String attribute, String text) {
		wait.until(ExpectedConditions.attributeToBe(Ele, attribute, text));
	}

	public void waitTillExpectedSizereaches(By locator,int expectedSize) {
		wait.until(driver ->driver.findElements(locator).size()==expectedSize);
	}


}
