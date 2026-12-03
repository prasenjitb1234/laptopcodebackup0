Feature: check user is able to add item to cart
Scenario Outline: successful add item to cart
Given Login should open in default browser
When Page Loads enter username and password and login to website
And add item to cart 
And go to cart 
Then item added to cart 
