package Tests;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"./MyTestTrackApp/Login.feature", "./MyTestTrackApp/Table.feature", "./MyTestTrackApp/Dropdown-demo.feature"},
		glue = {"Contents"}
)
public class TestRun extends AbstractTestNGCucumberTests {
}