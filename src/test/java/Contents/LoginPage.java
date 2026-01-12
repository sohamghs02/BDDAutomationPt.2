package Contents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPage {
	private WebDriver driver = new EdgeDriver();
	@Given("User is in the Home Page")
	public void user_is_in_the_home_page() {
	    driver.get("https://testtrack.org/");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}

	@When("User Clicks on Login Form Demo")
	public void user_clicks_on_login_form_demo() {
	    driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div[2]/div[2]/a[3]/div/h3")).click();
	}

	@When("User enters {string} and {string}")
	public void user_enters_and(String string, String string2) {
	    driver.findElement(By.id("username")).sendKeys(string);
	    driver.findElement(By.id("password")).sendKeys(string2);
	}

	@When("User Clicks on Submit button")
	public void user_clicks_on_submit_button() {
	    driver.findElement(By.id("login-submit")).click();
	}

	@Then("System shows {string}")
	public void system_shows(String string) throws InterruptedException {
		Thread.sleep(4000);
		System.out.println(driver.findElement(By.id("login-status")).getText());
		driver.quit();
	}
}
