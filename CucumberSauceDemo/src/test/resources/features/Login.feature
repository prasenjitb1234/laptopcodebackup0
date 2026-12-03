Feature: check user is able to login using valid credentials 
Scenario Outline: Login with multiple credentials
Given Login page should open in default browser 
When Page Loads click on username and enter <username> 
And click on password and enter <password>
And click on login button 
Then successful and <status>

Examples:
|username     | password |   status |

|standard_user     | secret_sauce |   true |
|locked_out_user     | secret_sauce |   false |
|problem_user     | secret_sauce |   true |