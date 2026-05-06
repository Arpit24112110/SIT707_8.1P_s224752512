package web.selenium;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TestStemGameFunctional {

	private WebDriver driver;
	private WebDriverWait wait;

	@Before
	public void setUp() {
		System.setProperty(
				"webdriver.chrome.driver",
				"C:\\Users\\LENOVO\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe"
		);

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, 10);
	}

	@After
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	@Test
	public void testLoginSuccessAndQuestionSequence() {
		driver.get("http://127.0.0.1:8080/login");

		driver.findElement(By.name("username")).sendKeys("ahsan");
		driver.findElement(By.name("passwd")).sendKeys("ahsan_pass");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		wait.until(ExpectedConditions.urlContains("/q1"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));

		driver.findElement(By.name("number1")).sendKeys("5");
		driver.findElement(By.name("number2")).sendKeys("3");
		driver.findElement(By.name("result")).sendKeys("8");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		wait.until(ExpectedConditions.urlContains("/q2"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));

		driver.findElement(By.name("number1")).sendKeys("10");
		driver.findElement(By.name("number2")).sendKeys("4");
		driver.findElement(By.name("result")).sendKeys("6");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		wait.until(ExpectedConditions.urlContains("/q3"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));

		driver.findElement(By.name("number1")).sendKeys("4");
		driver.findElement(By.name("number2")).sendKeys("5");
		driver.findElement(By.name("result")).sendKeys("20");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		wait.until(ExpectedConditions.urlContains("/success"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/success"));
		Assert.assertTrue(driver.getPageSource().contains("Congratulations"));
	}

	@Test
	public void testLoginFailureShowsErrorMessage() {
		driver.get("http://127.0.0.1:8080/login");

		driver.findElement(By.name("username")).sendKeys("wrong");
		driver.findElement(By.name("passwd")).sendKeys("wrong");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		wait.until(ExpectedConditions.urlContains("/login"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
		Assert.assertTrue(driver.getPageSource().contains("Incorrect credentials."));
	}

	@Test
	public void testQ1EmptyInputShowsValidationMessage() {
		driver.get("http://127.0.0.1:8080/q1");

		driver.findElement(By.cssSelector("input[type='submit']")).click();

		wait.until(ExpectedConditions.urlContains("/q1"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));
		Assert.assertTrue(driver.getPageSource().contains("Please enter valid numbers."));
	}

	@Test
	public void testQ1WrongAnswerShowsErrorMessage() {
		driver.get("http://127.0.0.1:8080/q1");

		driver.findElement(By.name("number1")).sendKeys("5");
		driver.findElement(By.name("number2")).sendKeys("3");
		driver.findElement(By.name("result")).sendKeys("10");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		wait.until(ExpectedConditions.urlContains("/q1"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer, try again."));
	}
}