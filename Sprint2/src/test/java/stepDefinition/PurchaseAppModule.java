package stepDefinition;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.CucumberHooks;
import io.cucumber.java.en.*;

import pages.PurchaseApp_POM;
import utils.ExcelUtils;
import utils.PropertiesReader;

public class PurchaseAppModule {
	private final String path = PropertiesReader.get("purchase.testdata.path");
	private WebDriver driver;
	private PurchaseApp_POM purchasepf;
	private List<String> data;
	
    public PurchaseAppModule() {
        this.driver = CucumberHooks.driver;
        this.purchasepf = new PurchaseApp_POM(driver);
    }
    
    public void fillData(String testid) {
    	data = ExcelUtils.getInputDataPurchase(path, testid);
    	System.out.println("Input Data: "+data);
    	purchasepf.setComputerQtyInput(data.get(5));
    	purchasepf.setLaptopQtyInput(data.get(6));
    	purchasepf.setMobileQtyInput(data.get(7));
    	purchasepf.setTelevisionQtyInput(data.get(8));
    	purchasepf.setRefrigeratorQtyInput(data.get(9));
    	
    	purchasepf.setComputerQtyChk(data.get(0));
    	purchasepf.setLaptopQtyChk(data.get(1));
    	purchasepf.setMobileQtyChk(data.get(2));
    	purchasepf.setTelevisionQtyChk(data.get(3));
    	purchasepf.setRefrigeratorQtyChk(data.get(4));
    }
    
    
    @Given("Successfully navigate to Purchase App Website")
    public void successfully_navigate_to_purchase_app_website() {
        driver.get(PropertiesReader.get("purchase.url"));
        driver.manage().window().maximize();
    }

    @When("Enter valid inputs from testData id {string}")
    public void enter_valid_data_from_test_data_id(String testid) {
    	fillData(testid);
    }

    @Then("Select an item for which quantity is given from testData id TC01")
    public void select_an_item_for_which_quantity_is_given_from_test_data_id_tc01() {
    	Assert.assertTrue(purchasepf.isDisplayedResult());
    	
    }

    @When("Enter Computer quantity from testData ID {string} and check the checkbox")
    public void enter_computer_quantity_from_test_data_id_and_check_the_checkbox(String testid) {
        fillData(testid);
    }

    @Then("Click on show button and validate from testData id TC02")
    public void click_on_show_button_and_validate_from_test_data_id_tc02() {
        purchasepf.clickShowBtn();
        Assert.assertTrue(purchasepf.isDisplayedTableData());
    }

    @When("Enter Mobile quantity from testData ID {string} and check the checkbox")
    public void enter_mobile_quantity_from_test_data_id_and_check_the_checkbox(String testid) {
        fillData(testid);
    }

    @Then("Click Show Selected Items and verify error message or no results displayed \\(TestData ID: TC03)")
    public void click_show_selected_items_and_verify_error_message_or_no_results_displayed_test_data_id_tc03() {
        purchasepf.clickShowBtn();
    	Assert.assertFalse(purchasepf.isDisplayedTableData());
    }

    @When("Enter Laptop quantity from testData ID {string} and check the checkbox")
    public void enter_laptop_quantity_from_test_data_id_and_check_the_checkbox(String testid) {
        fillData(testid);
    }

    @Then("verify warning, error element, or absence of any indication for TestData id TC04")
    public void verify_warning_error_element_or_absence_of_any_indication_for_test_data_id_tc04() {

        Assert.assertTrue(purchasepf.isDisplayedAlert());
    }

    @When("Select and input valid quantity from testData id {string}")
    public void select_and_input_valid_quantity_from_test_data_id(String testid) {
    	fillData(testid);
    }

    @Then("Select Show the selected items {string} from testData id TC05")
    public void select_show_the_selected_items_from_test_data_id_tc05(String selected) {
    	purchasepf.clickShowBtn();
    	Assert.assertTrue((purchasepf.getTableData()).contains(selected));
    	
    }

    @When("Enter Television quantity from testData ID {string} and check the checkbox")
    public void enter_television_quantity_from_test_data_id_and_check_the_checkbox(String testid) {
    	fillData(testid);
    }

    @Then("Click Show Selected Items and verify error or no results \\(TC06)")
    public void click_show_selected_items_and_verify_error_or_no_results_tc06() {
    	purchasepf.clickShowBtn();
    	Assert.assertFalse(purchasepf.isDisplayedTableData());
    }

    @Then("Select Show the selected items from testData id TC07")
    public void select_show_the_selected_items_from_test_data_id_tc07() {
    	purchasepf.clickShowBtn();
    	Assert.assertTrue((purchasepf.getTableData()).contains("Computer"));
    	Assert.assertTrue((purchasepf.getTableData()).contains(data.get(5)));
    	Assert.assertFalse((purchasepf.getTableData()).contains("Mobile"));
    }

    @Then("Calcualte and validate purchase cost from testData id TC08")
    public void calcualte_and_validate_purchase_cost_from_test_data_id_tc08() {
    	Assert.assertTrue((purchasepf.getResult()).contains(""+(Integer.parseInt(data.get(5))*Integer.parseInt(purchasepf.getComputerPrice()))));
    }

    @Then("Click on show then on hide to validate hide functionality")
    public void click_on_show_then_on_hide_to_validate_hide_functionality() {
        purchasepf.clickShowBtn();
        Assert.assertTrue(purchasepf.isDisplayedTableData());
        purchasepf.clickHideBtn();
        Assert.assertFalse(purchasepf.isDisplayedTableData());
    }


    @Then("Click on Show button and validate unavailablity of result table")
    public void click_on_show_button_and_validate_unavailablity_of_result_table() {
        purchasepf.clickShowBtn();
        Assert.assertTrue(purchasepf.getTableRowCount()<=1);
    }

    @When("select no item with or without quantity from testData id {string}")
    public void select_no_item_with_or_without_quantity(String testid) {
    	fillData(testid);
    }

    @When("Enter Computer quantity from testData ID {string} and check the checkbox and update the value after that")
    public void enter_computer_quantity_from_test_data_id_and_check_the_checkbox_and_update_the_value_after_that(String testid) {
    	data = ExcelUtils.getInputDataPurchase(path, testid);
    	String[] inputData = data.get(5).split("|");
    	String oldData = inputData[0];
    	String newData  = inputData[1];
    	purchasepf.setComputerQtyInput(oldData);
    	purchasepf.setComputerQtyChk(data.get(0));
    	purchasepf.clickShowBtn();
    	data = new ArrayList<String>();
    	data.add(newData);
    }

    @Then("Check if total updates after change")
    public void check_if_total_updates_after_change() {
    	Assert.assertTrue((purchasepf.getTableData()).contains(data.get(0)));
    }
}