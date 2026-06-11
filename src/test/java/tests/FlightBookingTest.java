package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.BookingPage;
import pages.ConfirmationPage;
import pages.FlightResultsPage;
import pages.HomePage;
import utils.ConfigReader;
import utils.JsonReader;
import utils.ScreenshotUtils;
import utils.WaitUtils;

public class FlightBookingTest extends BaseTest {

    @Test
    public void verifyFlightBookingFlow() {

        HomePage homePage = new HomePage(driver);

        homePage.selectDepartureCity(
                ConfigReader.get("departureCity"));

        WaitUtils.pause(2);

        homePage.selectDestinationCity(
                ConfigReader.get("destinationCity"));

        WaitUtils.pause(2);

        homePage.clickFindFlights();

        WaitUtils.pause(2);

        FlightResultsPage resultsPage =
                new FlightResultsPage(driver);

        Assert.assertTrue(
                resultsPage.areFlightsDisplayed());

        WaitUtils.pause(2);

        resultsPage.selectFirstFlight();

        WaitUtils.pause(2);

        BookingPage bookingPage =
                new BookingPage(driver);

        Assert.assertTrue(
                bookingPage.isBookingPageDisplayed());

        bookingPage.fillPassengerDetails(
                JsonReader.get("name"),
                JsonReader.get("address"),
                JsonReader.get("city"),
                JsonReader.get("state"),
                JsonReader.get("zipCode"));

        WaitUtils.pause(2);

        bookingPage.fillPaymentDetails(
                JsonReader.get("creditCardNumber"),
                JsonReader.get("creditCardMonth"),
                JsonReader.get("creditCardYear"),
                JsonReader.get("nameOnCard"));

        WaitUtils.pause(2);

        bookingPage.clickPurchaseFlight();

        WaitUtils.pause(2);

        ConfirmationPage confirmationPage =
                new ConfirmationPage(driver);

        Assert.assertTrue(
                confirmationPage.isBookingSuccessful());

        System.out.println(
                "=================================");

        System.out.println(
                "Flight Booking Successful");

        System.out.println(
                "Booking ID : " +
                confirmationPage.getBookingId());

        System.out.println(
                "=================================");

        ScreenshotUtils.capture(
                driver,
                "BookingConfirmation");
    }
}