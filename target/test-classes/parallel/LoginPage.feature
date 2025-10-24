Feature: Login Page feature

Scenario: Login Page title
Given User is on login page
When user gets the title of the page
And page title should be "Leaftaps - TestLeaf Automation Platform"

Scenario: Login with correct credentials
Given User is on login page
When user enters username "demosalesmanager"
And user enters password "crmsfa"
And user clicks on Login button
Then user clicks on crmsfa image icon
Then the user gets the home page title
And page title should be "My Home | opentaps CRM"
