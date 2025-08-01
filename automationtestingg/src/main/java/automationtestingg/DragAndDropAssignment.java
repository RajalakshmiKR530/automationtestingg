package automationtestingg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAssignment {
	
	
	public WebDriver driver;
	
	public void dragAndDrop()
	{
		
		
		driver = new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		WebElement drag = driver.findElement(By.xpath("//b[text()='DRAG ME TO MY TARGET!']"));
		
		Actions actions = new Actions(driver);
		actions.moveToElement(drag).click();
		actions.doubleClick(drag).perform();
		
		WebElement drop = driver.findElement(By.xpath("//div[@id='droppable']"));
		actions.dragAndDrop(drag, drop).build().perform();
		
	}
	
	public void doubleClick()
	{

		driver = new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		driver.manage().window().maximize();
		WebElement click = driver.findElement(By.xpath("//h2[text()='Double Click Me!']"));
		Actions actions = new Actions(driver);
		actions.doubleClick(click).perform();
		
		
	}
	
	public void holdAndRelease()
	{
		driver = new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		driver.manage().window().maximize();
		WebElement hold = driver.findElement(By.xpath("//div[@id='click-box']"));
		hold.click();
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		DragAndDropAssignment  draganddrop = new DragAndDropAssignment ();
		draganddrop.dragAndDrop();
		draganddrop.doubleClick();
		draganddrop.holdAndRelease();
		

	}

}
