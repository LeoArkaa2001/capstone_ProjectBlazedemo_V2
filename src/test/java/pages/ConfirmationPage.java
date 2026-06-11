package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationPage {

    @SuppressWarnings("unused")
	private WebDriver driver;

    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(tagName = "h1")
    private WebElement confirmationMessage;

    @FindBy(xpath = "//td[text()='Id']/following-sibling::td")
    private WebElement bookingId;

    public boolean isBookingSuccessful() {
        return confirmationMessage
                .getText()
                .contains("Thank you for your purchase today!");
    }

    public String getBookingId() {
        return bookingId.getText();
    }

    public String getConfirmationMessage() {
        return confirmationMessage.getText();
    }
}