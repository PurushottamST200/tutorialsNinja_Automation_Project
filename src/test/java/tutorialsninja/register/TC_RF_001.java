package tutorialsninja.register;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_001 {

//	public static void main(String[] args) {
	@Test //need to plugin testNG
	public void verifyRegisteringWithmandatoryFields() {	
	
		WebDriver driver = new ChromeDriver();//Ctrl+Shift+O => To import for the non-imported statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.id("input-firstname")).sendKeys("Purushottam");
		driver.findElement(By.id("input-lastname")).sendKeys("Kumar");
		driver.findElement(By.id("input-email")).sendKeys(generateNewString());
		driver.findElement(By.id("input-telephone")).sendKeys("12345");
		driver.findElement(By.id("input-password")).sendKeys("Purushottam");
		driver.findElement(By.id("input-confirm")).sendKeys("Purushottam");
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
		
		String expectedHeading = "Your Account Has Been Created!";
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[@id='common-success']//h1")).getText(), expectedHeading);
		
		String actualProperDetailsOne = "Congratulations! Your new account has been successfully created!";
		String actualProperDetailsTwo = "You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String actualProperDetailsThree = "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String actualProperDetailsFour = "Contact us";
		
		String expectedProperDetails = driver.findElement(By.id("content")).getText();
		
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsOne));
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsTwo));
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsThree));
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsFour));
		
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
		
		Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());
	}
	public String generateNewString() {
//	Date date = new Date();
//	String dateString = date.toString();	
//	String noSpaceDateString = dateString.replaceAll("\\s", "");
//	String noSpaceAndNoColonsDateString = noSpaceDateString.replaceAll("\\:", "");
//	String emailWithTimeStamp = noSpaceAndNoColonsDateString+"@gmail.com";
//	return emailWithTimeStamp;
	//OR
	String emailWithTimeStamp = new Date().toString().replaceAll("\\s", "").replaceAll("\\:", "")+ "@gmail.com";
	return emailWithTimeStamp;
	}
}
