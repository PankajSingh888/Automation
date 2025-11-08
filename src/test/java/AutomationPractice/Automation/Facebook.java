package AutomationPractice.Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("12345");

		WebElement password = driver.findElement(By.id("pass"));
		password.sendKeys("abcde");

		WebElement button = driver.findElement(By.name("login"));
		button.click();

	}

}
