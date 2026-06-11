package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookingPage {

    @SuppressWarnings("unused")
	private WebDriver driver;

    public BookingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(tagName = "h2")
    private WebElement bookingHeader;

    @FindBy(id = "inputName")
    private WebElement nameField;

    @FindBy(id = "address")
    private WebElement addressField;

    @FindBy(id = "city")
    private WebElement cityField;

    @FindBy(id = "state")
    private WebElement stateField;

    @FindBy(id = "zipCode")
    private WebElement zipCodeField;

    @FindBy(id = "creditCardNumber")
    private WebElement cardNumberField;

    @FindBy(id = "creditCardMonth")
    private WebElement cardMonthField;

    @FindBy(id = "creditCardYear")
    private WebElement cardYearField;

    @FindBy(id = "nameOnCard")
    private WebElement cardHolderField;

    @FindBy(css = "input[value='Purchase Flight']")
    private WebElement purchaseButton;

    public boolean isBookingPageDisplayed() {
        return bookingHeader.isDisplayed();
    }

    public void fillPassengerDetails(
            String name,
            String address,
            String city,
            String state,
            String zipCode) {

        nameField.sendKeys(name);
        addressField.sendKeys(address);
        cityField.sendKeys(city);
        stateField.sendKeys(state);
        zipCodeField.sendKeys(zipCode);
    }

    public void fillPaymentDetails(
            String cardNumber,
            String month,
            String year,
            String cardHolder) {

        cardNumberField.clear();
        cardNumberField.sendKeys(cardNumber);

        cardMonthField.clear();
        cardMonthField.sendKeys(month);

        cardYearField.clear();
        cardYearField.sendKeys(year);

        cardHolderField.sendKeys(cardHolder);
    }

    public void clickPurchaseFlight() {
        purchaseButton.click();
    }
}