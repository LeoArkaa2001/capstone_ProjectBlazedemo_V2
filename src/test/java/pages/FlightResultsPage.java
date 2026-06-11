package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FlightResultsPage {

    @SuppressWarnings("unused")
	private WebDriver driver;

    public FlightResultsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(tagName = "table")
    private WebElement flightsTable;

    @FindBy(xpath = "(//input[@value='Choose This Flight'])[1]")
    private WebElement firstFlightButton;

    public boolean areFlightsDisplayed() {
        return flightsTable.isDisplayed();
    }

    public void selectFirstFlight() {
        firstFlightButton.click();
    }
}