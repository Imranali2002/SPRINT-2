package stepDefinition;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.CucumberHooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.InvoiceApp_POM;
import utils.ExcelUtils;
import utils.PropertiesReader;

public class InvoiceAppModule {

	WebDriver driver;
	InvoiceApp_POM invoicepf;

	List<String> data;
	private final String path = PropertiesReader.get("invoice.testdata.path");

	public InvoiceAppModule() {
		this.driver = CucumberHooks.driver;
		this.invoicepf = new InvoiceApp_POM(driver);
	}

	public void fillForm(String testid) {
		data = ExcelUtils.getInputDataInvoice(path, testid);
		System.out.println("Input Data: " + data);
		
		invoicepf.setCustomerName(data.get(0));
		invoicepf.setCustomerInvoice(data.get(1));
		invoicepf.setCustomerType(data.get(2));
		invoicepf.setCustomerStatus(data.get(3));
		invoicepf.setCustomerCategory(data.get(4));
		invoicepf.setCustomerAmount(data.get(5));
		invoicepf.setCustomerMobileNum(data.get(6));
		invoicepf.setCustomerComments(data.get(7));
		invoicepf.submitForm();
	}

	@Given("Successfully navigate to Invoice App Website")
	public void Successfully_navigate_to_Invoice_App_Website() {
		driver.get(PropertiesReader.get("invoice.url"));
		driver.manage().window().maximize();

	}

	@When("Validate Customer Name using valid Input from testData id {string}")
	public void validate_customer_name_using_valid_input_from_test_data_id(String testid) {
		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC01")
	public void click_register_and_validate_output_message_for_test_data_id_tc01() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Validate Customer Name using invalid Input from testData id {string}")
	public void validate_customer_name_using_invalid_input_from_test_data_id(String testid) {

		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC02")
	public void click_register_and_validate_output_message_for_test_data_id_tc02() {
		Assert.assertTrue(invoicepf.isDisplayedResult());

	}

	@When("Validate Invoice Number using valid Input from testData id {string}")
	public void validate_invoice_number_using_valid_input_from_test_data_id(String testid) {
		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC03")
	public void click_register_and_validate_output_message_for_test_data_id_tc03() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Validate Invoice Number using invalid Input from testData id {string}")
	public void validate_invoice_number_using_invalid_input_from_test_data_id(String testid) {
		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC04")
	public void click_register_and_validate_output_message_for_test_data_id_tc04() {
		Assert.assertTrue(invoicepf.isDisplayedInvoiceError());
	}

	@When("Enter valid ten digit number in Mobile Number from testData id {string}")
	public void enter_valid_ten_digit_number_in_mobile_number_from_test_data_id(String testid) {
		fillForm(testid);

	}

	@Then("Click Register and validate output message for testData id TC05")
	public void click_register_and_validate_output_message_for_test_data_id_tc05() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Enter short or invalid number in Mobile Number from testData id {string}")
	public void enter_short_or_invalid_number_in_mobile_number_from_test_data_id(String testid) {
		fillForm(testid);
	}

	@Then("Click Submit and validate error or lack of success message from testData id TC06")
	public void click_submit_and_validate_error_or_lack_of_success_message_from_test_data_id_tc06() {
		Assert.assertFalse(invoicepf.isDisplayedResult());
	}

	@When("Leave Mobile Number field empty from testData id {string}")
	public void leave_mobile_number_field_empty_from_test_data_id(String testid) {

		fillForm(testid);
	}

	@Then("Click Submit and validate output message for testData id TC07")
	public void click_submit_and_validate_output_message_for_test_data_id_tc07() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Enter numeric value in Amount field from testData id {string}")
	public void enter_numeric_value_in_amount_field_from_test_data_id(String testid) {

		fillForm(testid);
	}

	@Then("Click Submit and validate output message for testData id TC08")
	public void click_submit_and_validate_output_message_for_test_data_id_tc08() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Enter alphabetic text in Amount field from testData id {string}")
	public void enter_alphabetic_text_in_amount_field_from_test_data_id(String testid) {

		fillForm(testid);
	}

	@Then("Click Register and validate error or lack of success message from testData id TC09")
	public void click_register_and_validate_error_or_lack_of_success_message_from_test_data_id_tc09() {
		Assert.assertFalse(invoicepf.isDisplayedResult());
	}

	@When("Leave amount field blank from testData id {string}")
	public void leave_amount_field_blank_from_test_data_id(String testid) {

		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC10")
	public void click_register_and_validate_output_message_for_test_data_id_tc10() {
		Assert.assertTrue(invoicepf.isDisplayedAmountError());
	}

	@When("Enter text in Comments field from testData id {string}")
	public void enter_text_in_comments_field_from_test_data_id(String testid) {

		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC11")
	public void click_register_and_validate_output_message_for_test_data_id_tc11() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Leave comments blank from testData id {string}")
	public void leave_comments_blank_from_test_data_id(String testid) {
		
		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC12")
	public void click_register_and_validate_output_message_for_test_data_id_tc12() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Select any status button from testData id {string}")
	public void select_any_status_button_from_test_data_id(String testid) {
		
		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC13")
	public void click_register_and_validate_output_message_for_test_data_id_tc13() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Leave the selection empty from testData id {string}")
	public void leave_the_selection_empty_from_test_data_id(String testid) {
		
		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC14")
	public void click_register_and_validate_output_message_for_test_data_id_tc14() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Select a category from dropdown from testData id {string}")
	public void select_a_category_from_dropdown_from_test_data_id(String testid) {
		
		fillForm(testid);
	}

	@Then("Click register and validate output message for testData id TC15")
	public void click_register_and_validate_output_message_for_test_data_id_tc15() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Do not select any category from testData id {string}")
	public void do_not_select_any_category_from_test_data_id(String testid) {
		
		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC16")
	public void click_register_and_validate_output_message_for_test_data_id_tc16() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Fill details and Click register from testData id {string}")
	public void fill_details_and_click_register_from_test_data_id(String testid) {
		
		fillForm(testid);
	}

	@Then("Find result on screen and validate output message for testData id TC17")
	public void find_result_on_screen_and_validate_output_message_for_test_data_id_tc17() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("select one user type from testData id {string}")
	public void select_one_user_type_from_test_data_id(String testid) {
		
		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC18")
	public void click_register_and_validate_output_message_for_test_data_id_tc18() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

	@When("Select multiple user type from testData id {string}")
	public void select_multiple_user_type_from_test_data_id(String testid) {
		
		fillForm(testid);
	}

	@Then("Click on Register and validate error or lack of success message from testData id TC19")
	public void click_on_register_and_validate_error_or_lack_of_success_message_from_test_data_id_tc19() {
		Assert.assertFalse(invoicepf.isDisplayedResult());
	}

	@When("Do not select user type from testData id {string}")
	public void do_not_select_user_type_from_test_data_id(String testid) {
		
		fillForm(testid);
	}

	@Then("Click Register and validate output message for testData id TC20")
	public void click_register_and_validate_output_message_for_test_data_id_tc20() {
		Assert.assertTrue(invoicepf.isDisplayedResult());
	}

}
