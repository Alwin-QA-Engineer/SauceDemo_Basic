package FunctionalTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

public class SauceDemoTest {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");

		WebDriver driver = new ChromeDriver(options);

		driver.get("https://www.saucedemo.com/");

		Thread.sleep(2000);

		driver.manage().window().maximize();

		// Verify title of the webpage

		String ExpectedTitle = "Swag Labs";

		String ActualTitle = driver.getTitle();

		System.out.println("The actual title of this webpage is : " + ActualTitle);

		Assert.assertEquals(ActualTitle, ExpectedTitle, "Title Mismatched");

		// user login

		WebElement username = driver.findElement(By.id("user-name"));

		username.sendKeys("standard_user");

		Thread.sleep(2000);

		WebElement password = driver.findElement(By.id("password"));

		password.sendKeys("secret_sauce");

		Thread.sleep(2000);

		WebElement loginBtn = driver.findElement(By.id("login-button"));

		loginBtn.click();

		Thread.sleep(4000);
		// Add product to cart

		WebElement backpack = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
		backpack.click();
		Thread.sleep(2000);
		WebElement cartIcon = driver.findElement(By.className("shopping_cart_link"));
		cartIcon.click();
		Thread.sleep(4000);
		// remove product from cart
		Thread.sleep(4000);
		WebElement removeItem = driver.findElement(By.id("remove-sauce-labs-backpack"));
		removeItem.click();

	}

}
