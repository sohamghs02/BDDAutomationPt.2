Feature: User checks the mission type status after clicking the mission type dropdown
Scenario: User Successfully checks the mission status

Given User Home Page
When User clicks on Dropdown and Select Demo Page
And User clicks on Scientific Research from Mission type Dropdown
And User clicks on FE Chen from Crew Assignment Dropdown
And User clicks on Priority level HIGH from Priority Level Dropdown
And User clicks on FE Chen from Crew Assignment Dropdown
And User clicks on Backup Systems Check from Protocol Selection Dropdown
Then User Checks and Prints the Mission Summary