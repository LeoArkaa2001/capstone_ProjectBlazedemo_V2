package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

    @SuppressWarnings("unused")
	private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "fromPort")
    private WebElement departureDropdown;

    @FindBy(name = "toPort")
    private WebElement destinationDropdown;

    @FindBy(css = "input[type='submit']")
    private WebElement findFlightsButton;

    public void selectDepartureCity(String city) {
        Select select = new Select(departureDropdown);
        select.selectByVisibleText(city);
    }

    public void selectDestinationCity(String city) {
        Select select = new Select(destinationDropdown);
        select.selectByVisibleText(city);
    }

    public void clickFindFlights() {
        findFlightsButton.click();
    }
}
