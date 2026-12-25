Feature: Search Profiles


Scenario: Search profiles when user click the search button

Given user hit the JODI matrimony url
And user click the signup button
And user enters the username and password in the singup section
And user clicks the create account button
And user will be navigate to the home page
When user enters the criteria and click the search button
Then user can see the profiles

@divya
Scenario Outline: Search profiles when user click the search button

Given user hit the JODI matrimony url
And user click the signup button
And user enters the "<username>" and "<password>" in the singup section
And user clicks the create account button
And user will be navigate to the home page
When user enters the criteria and click the search button
Then user can see the profiles


Examples:

|username|password|
|Divya|12345|
|Vinoth|6789|
|Johan|4567|
|baba|2345|

@divya
Scenario Outline: Search profiles when user click the search button

Given user hit the JODI matrimony url
And user click the signup button
And user enters the "<username>" and "<password>" in the singup section
And user clicks the create account button
And user will be navigate to the home page
When user enters the criteria and click the search button
Then user can see the profiles


Examples:

|username|password|
|Divya|12345|
|Vinoth|6789|
|Johan|4567|
|baba|2345|

@vinoth
Scenario Outline: Search profiles when user click the search button

Given user hit the JODI matrimony url
And user click the signup button
And user enters the "<username>" and "<password>" in the singup section
And user clicks the create account button
And user will be navigate to the home page
When user enters the criteria and click the search button
Then user can see the profiles


Examples:

|username|password|
|Divya|12345|
|Vinoth|6789|
|Johan|4567|
|baba|2345|

