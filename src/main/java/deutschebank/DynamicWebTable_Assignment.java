package deutschebank;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicWebTable_Assignment {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://practice.expandtesting.com/dynamic-table");
		WebElement tableElement=driver.findElement(By.xpath("//table[contains(@class,'table')]"));
		List<WebElement> headerList=tableElement.findElements(By.xpath(".//thead/tr/th"));
		
//		for(WebElement header:headerList) {
//			System.out.println(header.getText());
//			
//		}
		HashMap<String, Integer> headerMap=new HashMap<>();
		for(int index=0;index < headerList.size();index++) {
			 //System.out.println(headerList.get(index).getText()+ " " +index);
			headerMap.put(headerList.get(index).getText().toLowerCase(), index);
		}
		System.out.println(headerMap);
		
		List<WebElement>rowList=tableElement.findElements(By.xpath(".//tbody/tr"));
		List<TaskPojo>taskList=null;
		for(WebElement row : rowList) {
			List<WebElement>dataList=row.findElements(By.xpath(".//td"));
//			System.out.println(dataList.get(0).getText());// col data
//			System.out.println(dataList.get(1).getText());
//			System.out.println(dataList.get(2).getText());
//			System.out.println(dataList.get(3).getText());
//			System.out.println(dataList.get(4).getText());
			taskList=new ArrayList<>();
			taskList.add(new TaskPojo(dataList.get(headerMap.get("name")).getText(),
					                  dataList.get(headerMap.get("memory")).getText(),
					                  dataList.get(headerMap.get("cpu")).getText(),
					                  dataList.get(headerMap.get("network")).getText(),
					                  dataList.get(headerMap.get("disk")).getText()));
			
//		}
	}
		for(TaskPojo task:taskList) {
		    System.out.println(task);
		}
		List<TaskPojo> result=taskList.stream().filter(x->x.getName().contains("Chrome")).toList();
		System.out.println(result);
		
	}
}

