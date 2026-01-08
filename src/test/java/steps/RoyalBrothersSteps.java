package steps;

import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;

import java.util.List;

public class RoyalBrothersSteps {

    Playwright playwright;
    Browser browser;
    Page page;

    @Before
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = browser.newPage();
    }

    @Given("user opens Royal Brothers website")
    public void openWebsite() {
        page.navigate("https://www.royalbrothers.com/");
        Assert.assertTrue(page.title().contains("Royal Brothers"));
    }

    @When("user selects city {string}")
    public void selectCity(String city) {
        page.click("text=Select City");
        page.fill("input[placeholder='Search city']", city);
        page.click("text=" + city);
    }

    @And("user selects pickup {string} {string}")
    public void selectPickup(String date, String time) {
        page.click("text=Pickup Date");
        page.click("text=" + date);
        page.click("text=" + time);
    }

    @And("user selects drop {string} {string}")
    public void selectDrop(String date, String time) {
        page.click("text=Drop Date");
        page.click("text=" + date);
        page.click("text=" + time);
    }

    @And("user clicks on search")
    public void clickSearch() {
        page.click("button:has-text('Search')");
    }

    @Then("selected date and time should be visible")
    public void validateDateAndTime() {
        Assert.assertTrue(page.locator("text=Pickup").isVisible());
        Assert.assertTrue(page.locator("text=Dropoff").isVisible());
    }

    @And("user applies location filter {string}")
    public void applyLocationFilter(String location) {
        page.click("text=Location");
        page.click("text=" + location);

        Assert.assertTrue(
                page.locator("text=" + location).isVisible()
        );
    }

    @Then("user collects and prints bike details")
    public void collectBikeDetails() {

        List<ElementHandle> bikes = page.querySelectorAll(".bike-card");

        for (ElementHandle bike : bikes) {
            String model =
                    bike.querySelector(".bike-name").innerText();
            String availableAt =
                    bike.querySelector(".bike-location").innerText();

            Assert.assertFalse(model.isEmpty());
            Assert.assertFalse(availableAt.isEmpty());

            System.out.println(
                    "Bike Model: " + model +
                            " | Available At: " + availableAt
            );
        }
    }

    @After
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}
