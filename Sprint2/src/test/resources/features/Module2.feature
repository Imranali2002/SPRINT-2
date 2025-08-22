#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
@Module:PurchaseApp
Feature: testing site2
 	Background: 
 		Given Successfully navigate to Purchase App Website
  @Tester:Abhigyan
  Scenario: Selected Items Validation 
    When Enter valid inputs from testData id 'TC01'
    Then Select an item for which quantity is given from testData id TC01
  @Tester:Abhigyan
  Scenario:  Validate quantity format : Valid numeric input within stock limit
		When Enter Computer quantity from testData ID 'TC02' and check the checkbox
		Then Click on show button and validate from testData id TC02
  @Tester:Hemant
  Scenario: Validate quantity format : Invalid input
		When Enter Mobile quantity from testData ID 'TC03' and check the checkbox
		Then Click Show Selected Items and verify error message or no results displayed (TestData ID: TC03)
  @Tester:Hemant
  Scenario: Validate quantity format : Entry value beyond available stock
		When Enter Laptop quantity from testData ID 'TC04' and check the checkbox
		Then verify warning, error element, or absence of any indication for TestData id TC04
  @Tester:Hemant
  Scenario: Validate required fields: Selected items valid input
		When Select and input valid quantity from testData id 'TC05'
		Then Select Show the selected items 'Computer' from testData id TC05
  @Tester:Hemant
  Scenario:  Validate quantity format : Negative quantity values
		When Enter Television quantity from testData ID 'TC06' and check the checkbox
		Then Click Show Selected Items and verify error or no results (TC06)
  @Tester:Hemant
  Scenario: Validate show items : Display only selected items and their quantities
		When Enter Computer quantity from testData ID 'TC07' and check the checkbox
		Then Select Show the selected items from testData id TC07
  @Tester:Vishnu
  Scenario: Validate Total Purchase Cost Calculation
  		When Enter Computer quantity from testData ID 'TC08' and check the checkbox
		Then  Calcualte and validate purchase cost from testData id TC08
  @Tester:Vishnu
  Scenario: Validate show items : Hide the selected items section
		When Enter Television quantity from testData ID 'TC09' and check the checkbox
		Then Click on show then on hide to validate hide functionality
  @Tester:Vishnu
  Scenario: Validate show items : No items are selected
		Then Click on Show button and validate unavailablity of result table
  @Tester:Vishnu
  Scenario: Validate required fields: Selecting no item with or without quantity
		When select no item with or without quantity from testData id 'TC11'
		Then Click on Show button and validate unavailablity of result table
  @Tester:Vishnu
  Scenario: Validate Total Purchase Cost for updated quantity
		When Enter Computer quantity from testData ID 'TC12' and check the checkbox and update the value after that
		Then Check if total updates after change


 

