package chroma;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class runn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.croma.com/");
		driver.findElement(By.xpath("//span[@class='menu-icon-hamb']")).click();
		Actions ac = new Actions(driver);
		WebElement HA= driver.findElement(By.xpath("//h4[normalize-space()='Home Appliances']"));
		ac.moveToElement(HA).perform();
		driver.findElement(By.xpath("//h5[normalize-space()='Air Conditioners']")).click();
		
	}

}
