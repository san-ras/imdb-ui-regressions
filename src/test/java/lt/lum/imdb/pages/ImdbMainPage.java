package lt.lum.imdb.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.ElementNotFound;
import io.qameta.allure.Step;
import org.openqa.selenium.TimeoutException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class ImdbMainPage {

    static final Logger log = LoggerFactory.getLogger(ImdbMainPage.class);
    private static final String SEARCH_RESULT_TITLE = ".searchResult__constTitle";
    private static final String IMDB_URL = "https://www.imdb.com";

    @Step("Open main IMDB page")
    public ImdbMainPage openMainImdbPage() {
        open(IMDB_URL);
        rejectCookiesIfPresent();
        return this;
    }

    @Step("Search for {query} in search bar")
    public void searchForString(String query) {
        log.info("Trying to search for {}", query);
        $("[data-testid='suggestion-search']")
                .setValue(query);
        $$(SEARCH_RESULT_TITLE)
                .shouldBe(sizeGreaterThan(0));
    }

    @Step("Get title of movie no. {numberInDropdownList}")
    public String getDropdownTitleByNumber(int numberInDropdownList) {
        SelenideElement dropdownItem = $(String.format("#react-autowhatever-navSuggestionSearch--item-%d", numberInDropdownList));
        dropdownItem.shouldBe(appear, Duration.ofSeconds(4));
        return dropdownItem.$(SEARCH_RESULT_TITLE).getText();
    }

    @Step("Click on the movie {title} in dropdown list")
    public ImdbMoviePage clickDropdownMovieByTitle(String title) {
        log.info("Trying to click dropdown movie by title {}", title);
        $$(SEARCH_RESULT_TITLE)
                .findBy(text(title))
                .click();
        return new ImdbMoviePage();
    }

    @Step("Check if cookies are present and reject them")
    public void rejectCookiesIfPresent() {
        try {
            $("[data-testid='reject-button']")
                    .should(appear, Duration.ofSeconds(4))
                    .click();
        } catch (ElementNotFound | TimeoutException ignored) {
            log.info("Cookie reject button not present. Skipping.");
        }
    }

}
