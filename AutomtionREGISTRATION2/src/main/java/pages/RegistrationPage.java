package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {
    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "firstName") WebElement firstName;
    @FindBy(name = "lastName") WebElement lastName;
    @FindBy(name = "phone") WebElement phone;
    @FindBy(id = "userName") WebElement email;
    @FindBy(name = "address1") WebElement address;
    @FindBy(name = "city") WebElement city;
    @FindBy(name = "state") WebElement state;
    @FindBy(name = "postalCode") WebElement postalCode;
    @FindBy(name = "email") WebElement username;
    @FindBy(name = "password") WebElement password;
    @FindBy(name = "confirmPassword") WebElement confirmPassword;
    @FindBy(name = "submit") WebElement submitBtn;

    public void registerUser(String fName, String lName, String ph, String mail,
                             String addr, String cty, String st, String zip,
                             String user, String pass, String confPass) {
        firstName.clear(); firstName.sendKeys(fName);
        lastName.clear(); lastName.sendKeys(lName);
        phone.clear(); phone.sendKeys(ph);
        email.clear(); email.sendKeys(mail);
        address.clear(); address.sendKeys(addr);
        city.clear(); city.sendKeys(cty);
        state.clear(); state.sendKeys(st);
        postalCode.clear(); postalCode.sendKeys(zip);
        username.clear(); username.sendKeys(user);
        password.clear(); password.sendKeys(pass);
        confirmPassword.clear(); confirmPassword.sendKeys(confPass);
        submitBtn.click();
    }
}
