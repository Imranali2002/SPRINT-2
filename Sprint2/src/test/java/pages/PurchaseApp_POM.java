package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.PropertiesReader;

public class PurchaseApp_POM {
	private WebDriverWait wait;
	public PurchaseApp_POM(WebDriver driver){
		PageFactory.initElements(driver, this);
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(PropertiesReader.getInt("timeout")));
	}
	
	

	@FindBy(id = "ComputerCheck") private WebElement computerQtyChk;
	@FindBy(id = "LaptopCheck") private WebElement laptopQtyChk;
	@FindBy(id = "MobileCheck") private WebElement mobileQtyChk;
	@FindBy(id = "TelevisionCheck") private WebElement televisionQtyChk;
	@FindBy(id = "RefrigeratorCheck") private WebElement refrigeratorQtyChk;

	@FindBy(id = "ComputerQuantity") private WebElement computerQtyInput;
	@FindBy(id = "LaptopQuantity") private WebElement laptopQtyInput;
	@FindBy(id = "MobileQuantity") private WebElement mobileQtyInput;
	@FindBy(id = "TelevisionQuantity") private WebElement televisionQtyInput;
	@FindBy(id = "RefrigeratorQuantity") private WebElement refrigeratorQtyInput;

    @FindBy(id = "show") private WebElement showBtn;
    @FindBy(id = "hide") private WebElement hideBtn;
    @FindBy(xpath="//*[@id=\"itemtable\"]//tr[2]/td[3]") private WebElement computerPrice;
    
	@FindBy(id="errormsg") private WebElement errorMsg;
    @FindBy(id = "result") private WebElement result;
    @FindBy(xpath = "//*[@id='showOrHide']/table") private WebElement tableData;
    
    @FindBy(xpath="//*[@id='showOrHide']/table//tr") private List<WebElement> tableRows;
    
    public void setComputerQtyChk(String value) {
        if ("Yes".equalsIgnoreCase(value) && !computerQtyChk.isSelected()) {
            computerQtyChk.click();
        }
    }

    public void setLaptopQtyChk(String value) {
        if ("Yes".equalsIgnoreCase(value) && !laptopQtyChk.isSelected()) {
            laptopQtyChk.click();
        }
    }

    public void setMobileQtyChk(String value) {
        if ("Yes".equalsIgnoreCase(value) && !mobileQtyChk.isSelected()) {
            mobileQtyChk.click();
        }
    }

    public void setTelevisionQtyChk(String value) {
        if ("Yes".equalsIgnoreCase(value) && !televisionQtyChk.isSelected()) {
            televisionQtyChk.click();
        }
    }

    public void setRefrigeratorQtyChk(String value) {
        if ("Yes".equalsIgnoreCase(value) && !refrigeratorQtyChk.isSelected()) {
            refrigeratorQtyChk.click();
        }
    }


    public void setComputerQtyInput(String qty) {
        if (!qty.equalsIgnoreCase("0")) {
            computerQtyInput.clear();
            computerQtyInput.sendKeys(qty);
        }
    }

    public void setLaptopQtyInput(String qty) {
        if (!qty.equalsIgnoreCase("0")) {
            laptopQtyInput.clear();
            laptopQtyInput.sendKeys(qty);
        }
    }

    public void setMobileQtyInput(String qty) {
        if (!qty.equalsIgnoreCase("0")) {
            mobileQtyInput.clear();
            mobileQtyInput.sendKeys(qty);
        }
    }

    public void setTelevisionQtyInput(String qty) {
        if (!qty.equalsIgnoreCase("0")) {
            televisionQtyInput.clear();
            televisionQtyInput.sendKeys(qty);
        }
    }

    public void setRefrigeratorQtyInput(String qty) {
        if (!qty.equalsIgnoreCase("0")) {
            refrigeratorQtyInput.clear();
            refrigeratorQtyInput.sendKeys(qty);
        }
    }


    public void clickShowBtn() {
        showBtn.click();
    }

    public void clickHideBtn() {
        hideBtn.click();
    }
    
    public boolean isDisplayedErrorMsg() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(errorMsg)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isDisplayedResult() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(result)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isDisplayedTableData() {
    	try {
    		return wait.until(ExpectedConditions.visibilityOf(tableData)).isDisplayed();
    	}
    	catch(Exception e) {
    		return false;
    	}
    }
    
    public boolean isDisplayedAlert() {
    	try {
    		wait.until(ExpectedConditions.alertIsPresent());
    		return true;
    	}
    	catch(Exception e) {
    		return false;
    	}
    }
    public String getResult() {
      	try {
    		return wait.until(ExpectedConditions.visibilityOf(result)).getText();
    	}
    	catch(Exception e){
    		return "";
    	}
    }
    public String getTableData() {
    	try {
    		return wait.until(ExpectedConditions.visibilityOf(tableData)).getText();
    	}
    	catch(Exception e){
    		return "";
    	}
    }
    public String getComputerPrice() {
    	return computerPrice.getText();
    }
    
    public int getTableRowCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(tableRows));
            return tableRows.size();
        } catch (Exception e) {
            return 0;
        }
    }


    
}
