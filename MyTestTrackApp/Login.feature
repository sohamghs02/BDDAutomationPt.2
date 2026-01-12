Feature: Testing Login Form Demo
Scenario: User Successfully Logs into the Server
Given User is in the Home Page
When User Clicks on Login Form Demo
And User enters "<username>" and "<password>"
And User Clicks on Submit button
Then System shows "<result>"

Examples:
|	username	    |	password	|	result		           |
|	 testuser	    |	password123	|	AUTHENTICATED |
|	incorrectUser	|	password123	|   ACCESS DENIED             |
|	 testuser	    |	incorrectPassword	| ACCESS DENIED       |