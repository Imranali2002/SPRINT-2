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
@Module:InvoiceApp
Feature: testing site1
	Background:
		Given Successfully navigate to Invoice App Website
		
  @Tester:xyz	
  Scenario: Validate Required Fields: Customer Name using valid input
    When Validate Customer Name using valid Input from testData id 'TC01'
    Then Click Register and validate output message for testData id TC01

  @Tester:xyz
  Scenario: Validate Required Field: Customer Name using invalid input
    When Validate Customer Name using invalid Input from testData id 'TC02' 
    Then Click Register and validate output message for testData id TC02

  @Tester:xyz
  Scenario: Validate Required Field: Invoice Number with valid input
    When Validate Invoice Number using valid Input from testData id 'TC03' 
    Then Click Register and validate output message for testData id TC03
  
  @Tester:xyz
  Scenario: Validate Required Field: Invoice Number with invalid input
    When Validate Invoice Number using invalid Input from testData id 'TC04' 
    Then Click Register and validate output message for testData id TC04
    
  @Tester:xyz
  Scenario: Validate Optional Field: Mobile Number with valid input
    When Enter valid ten digit number in Mobile Number from testData id 'TC05'
    Then Click Register and validate output message for testData id TC05
  @Tester:xyz
  Scenario: Validate Optional Field: Mobile Number with invalid input
    When Enter short or invalid number in Mobile Number from testData id 'TC06'
    Then Click Submit and validate error or lack of success message from testData id TC06
  @Tester:xyz
  Scenario: Validate Optional Field: Mobile Number without input
    When Leave Mobile Number field empty from testData id 'TC07'
    Then Click Submit and validate output message for testData id TC07
    
  @Tester:xyz
  Scenario: Validate Required Fields: Amount using valid input
    When Enter numeric value in Amount field from testData id 'TC08'
    Then Click Submit and validate output message for testData id TC08
    
  @Tester:xyz
  Scenario: Validate Required Fields: Amount using invalid input
    When Enter alphabetic text in Amount field from testData id 'TC09'
    Then Click Register and validate error or lack of success message from testData id TC09
    
  @Tester:xyz
  Scenario: Validate Required Fields: Amount using empty input
    When Leave amount field blank from testData id 'TC10'
    Then Click Register and validate output message for testData id TC10

  @Tester:xyz
  Scenario: Validate Optional Field – Comments with comment entered
    When Enter text in Comments field from testData id 'TC11'
    Then Click Register and validate output message for testData id TC11
  @Tester:xyz
  Scenario: Validate Optional Field – Comments with empty input
    When Leave comments blank from testData id 'TC12'
    Then Click Register and validate output message for testData id TC12
  @Tester:xyz
  Scenario: Validate Status Selection with a status selected
    When Select any status button from testData id 'TC13'
    Then Click Register and validate output message for testData id TC13
  @Tester:xyz
  Scenario: Validate Status Selection with empty selection
    When Leave the selection empty from testData id 'TC14'
    Then Click Register and validate output message for testData id TC14
  @Tester:xyz
  Scenario: Validate Category Selection with a category selected
    When Select a category from dropdown from testData id 'TC15'
    Then Click register and validate output message for testData id TC15
  @Tester:xyz
  Scenario: Validate Category Selection with no category selected
    When Do not select any category from testData id 'TC16'
    Then Click Register and validate output message for testData id TC16
  @Tester:xyz
  Scenario: Validate Confirm Success Message on Submission
    When Fill details and Click register from testData id 'TC17'
    Then Find result on screen and validate output message for testData id TC17
  @Tester:xyz
  Scenario: Validate Formats : Selecting one user type
    When select one user type from testData id 'TC18'
    Then Click Register and validate output message for testData id TC18
  @Tester:xyz
  Scenario: Validate Format : Selecting multiple user types
    When Select multiple user type from testData id 'TC19'
    Then Click on Register and validate error or lack of success message from testData id TC19
  @Tester:xyz
  Scenario: Validate Format: No user type selected
    When Do not select user type from testData id 'TC20'
    Then Click Register and validate output message for testData id TC20
