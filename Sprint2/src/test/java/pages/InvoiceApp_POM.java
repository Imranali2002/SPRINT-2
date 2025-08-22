package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class InvoiceApp_POM {
	public InvoiceApp_POM(WebDriver driver){
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="name") private WebElement customerName;
	@FindBy(id="number") private WebElement customerInvoice;
	@FindBy(id="oldUser") private WebElement customerTypeOld;
	@FindBy(id="newUser") private WebElement customerTypeNew;
	@FindBy(xpath="//input[@type='radio' and @value='Pending']") private WebElement customerStatusPending;
	@FindBy(xpath="//input[@type='radio' and @value='Approved']") private WebElement customerStatusApproved;
	@FindBy(xpath="//input[@type='radio' and @value='Rejected']") private WebElement customerStatusRejected;
	@FindBy(xpath="//select[1]") private WebElement customerCategory;
	@FindBy(name="amount") private WebElement customerAmount;
	@FindBy(name="num") private WebElement customerMobileNum;
	@FindBy(name="comments") private WebElement customerComments;
	@FindBy(id="submit") private WebElement customerRegister;
	@FindBy(id="result") private WebElement customerResult;
	@FindBy(id="error1") private WebElement nameError;
	@FindBy(id="error3") private WebElement invoiceError;
	@FindBy(id="error4") private WebElement amountError;
	
	public void setCustomerName(String name) {
	    customerName.sendKeys(name);
	}

	public void setCustomerInvoice(String invoiceNumber) {
	    customerInvoice.sendKeys(invoiceNumber);
	}

	public void setCustomerType(String type) {
		if (type.equalsIgnoreCase("Old User")) {
			customerTypeOld.click();
		}
		else if(type.equalsIgnoreCase("New User")){
			customerTypeNew.click();
		}
		else if(type.equalsIgnoreCase("All")){
			customerTypeOld.click();
			customerTypeNew.click();
		}
	}
	public void setCustomerStatus(String status) {
		if(status.equalsIgnoreCase("Pending")) {
			customerStatusPending.click();
		}
		else if (status.equalsIgnoreCase("Approved")) {
			customerStatusApproved.click();
		}
		else if (status.equalsIgnoreCase("Rejected")) {
			customerStatusRejected.click();
		}
	}
	public void setCustomerCategory(String category) {
		try {
			Select selector = new Select(customerCategory);
			selector.selectByIndex(0);
		} 
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void setCustomerAmount(String amount) {
		customerAmount.sendKeys(amount);
	}
	public void setCustomerMobileNum(String mobile) {
		customerMobileNum.sendKeys(mobile);
	}
	public void setCustomerComments(String comments) {
		customerComments.sendKeys(comments);
	}
	public void submitForm() {
		customerRegister.click();
	}
	public boolean isDisplayedResult() {
		return customerResult.isDisplayed();
	}
	public boolean isDisplayedNameError() {
		return nameError.isDisplayed();
	}
	public boolean isDisplayedInvoiceError() {
		return invoiceError.isDisplayed();
	}
	public boolean isDisplayedAmountError() {
		return amountError.isDisplayed();
	}
	public String getResult() {
		try {
			return customerResult.getText();
		}
		catch(Exception e){
			return "";
		}
	}
	public String getNameError() {
		try {
			return nameError.getText();
		}
		catch(Exception e){
			return "";
		}
	}
	public String getInvoiceError() {
		try {
			return invoiceError.getText();
		}
		catch(Exception e){
			return "";
		}
	}
	public String getAmountError() {
		try {
			return amountError.getText();
		}
		catch(Exception e){
			return "";
		}
	}
}
