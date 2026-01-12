package Contents;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TableSorting {
	WebDriver driver = new EdgeDriver();
	@Given("user is on HomePage")
	public void user_is_on_home_page() {
	    driver.get("https://testtrack.org/");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}

	@When("User clicks on Table Demo")
	public void user_clicks_on_table_demo() {
	    driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div[2]/div[2]/a[6]/div")).click();
	}

	@When("Click on Crew")
	public void click_on_crew() {
	    driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div[2]/div/div[2]/div[2]/div[1]/div/table/thead/tr/th[8]/div")).click();
	}

	@Then("User has successfully sorted the table")
	public void user_has_successfully_sorted_the_table() throws InterruptedException {
		WebElement tableBody = driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div[2]/div/div[2]/div[2]/div[1]/div/table/tbody"));
		  List<WebElement>rows = tableBody.findElements(By.tagName("tr"));
		  List<Integer>crewData = new ArrayList<>();
		  //for each row get the last row data;
		  for(WebElement row : rows) {
			  List<WebElement>l = row.findElements(By.tagName("td"));
			  crewData.add(Integer.parseInt(l.get(l.size() - 1).getText().split(" ")[0]));
			  System.out.println(crewData.get(crewData.size() - 1));
		  }
		  for(int i = 0; i < crewData.size() - 1; i++) {
			  if(crewData.get(i) > crewData.get(i+1)) {
				  assertTrue(false);
			  }
		  }
		  assertTrue(true);
		  
		  System.out.println(driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/ol/li")).getText());
		  Thread.sleep(4000);
		  driver.quit();
	}
}
