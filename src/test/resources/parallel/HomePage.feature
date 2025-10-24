Feature: Home Page Feature

Background:
Given user is already logged in to application
|username|password|
|demosalesmanager|crmsfa|

@homepage
Scenario: Home Page title
Given user is on homepage
When user gets the title of the page
And page title should be "My Home | opentaps CRM"

@homepage
Scenario: Homee Page Menu Validation
Given user is on homepage
Then user gets the top menu values
|My Home|
|Leads|
|Contacts|
|Accounts|
|Cases|
|Activities|
|Opportunities|
|Quotes|
|Orders|
|Forecasts|
|Marketing|
|Partners|
|Teams|
|Reports|
|opentaps|
And top menu section count should be 15