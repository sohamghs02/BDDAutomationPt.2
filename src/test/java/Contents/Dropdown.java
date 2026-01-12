package Contents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Dropdown {

    WebDriver driver = new EdgeDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @Given("User Home Page")
    public void user_is_in_the_home_page() {
        driver.get("https://testtrack.org/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @When("User clicks on Dropdown and Select Demo Page")
    public void user_clicks_on_dropdown_and_select_demo_page() {
        driver.findElement(
            By.xpath("//*[@id='root']/div[2]/div[2]/div[2]/a[4]/div/h3")
        ).click();
    }

    // ------------------ MISSION TYPE ------------------
    @When("User clicks on Scientific Research from Mission type Dropdown")
    public void select_mission_type() {
        selectFromRadixDropdown("mission-select", "Scientific Research");
    }

    // ------------------ CREW ASSIGNMENT ------------------
    @When("User clicks on FE Chen from Crew Assignment Dropdown")
    public void select_crew_assignment() {
        selectFromRadixDropdown("crew-select", "FE Chen");
    }

    // ------------------ PRIORITY LEVEL ------------------
    @When("User clicks on Priority level HIGH from Priority Level Dropdown")
    public void select_priority_level() {
        selectFromRadixDropdown("priority-select", "HIGH - Within 24 Hours");
//     
    }

    // ------------------ PROTOCOL BUTTON ------------------
    @When("User clicks on Backup Systems Check from Protocol Selection Dropdown")
    public void user_clicks_on_backup_systems_check_from_protocol_selection_dropdown() {
    	By backupButton = By.xpath(
    	        "//*[@id='root']/div[2]/div[2]/div/div[2]/div[2]/div[3]/div/div[2]/button"
    	    );

    	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	    WebElement button = wait.until(ExpectedConditions.elementToBeClickable(backupButton));

    	    ((JavascriptExecutor) driver).executeScript(
    	        "arguments[0].scrollIntoView({block:'center'});", button
    	    );

    	    button.click();
    }

    // ------------------ VERIFY SUMMARY ------------------
    @Then("User Checks and Prints the Mission Summary")
    public void user_checks_and_prints_the_mission_summary() throws InterruptedException {

        Thread.sleep(4000);

        System.out.println(driver.findElement(
            By.xpath("//*[@id='root']/div[2]/div[2]/div/div[4]/div[2]/div/div[1]")
        ).getText());

        System.out.println(driver.findElement(
            By.xpath("//*[@id='root']/div[2]/div[2]/div/div[4]/div[2]/div/div[2]")
        ).getText());

        System.out.println(driver.findElement(
            By.xpath("//*[@id='root']/div[2]/div[2]/div/div[4]/div[2]/div/div[3]")
        ).getText());

        System.out.println(driver.findElement(
            By.xpath("//*[@id='root']/div[2]/div[2]/div/div[4]/div[2]/div/div[6]")
        ).getText());

        System.out.println(driver.findElement(
            By.xpath("//*[@id='root']/div[2]/div[2]/div/div[4]/div[2]/div/div[7]")
        ).getText());

        driver.quit();
    }

    private void selectFromRadixDropdown(String dropdownId, String optionText) {

        WebElement dropdown = driver.findElement(By.id(dropdownId));
        dropdown.click();

        String listboxId = dropdown.getAttribute("aria-controls");

        By option = By.xpath(
            "//*[@id='" + listboxId + "']//*[@role='option' and contains(.,'" + optionText + "')]"
        );

        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }
}
