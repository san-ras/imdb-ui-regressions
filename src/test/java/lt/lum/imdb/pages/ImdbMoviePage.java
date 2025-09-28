package lt.lum.imdb.pages;


import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static lt.lum.imdb.pages.ImdbMainPage.log;

public class ImdbMoviePage {

    public static final String CAST_ITEM_ACTOR = "[data-testid=\"title-cast-item__actor\"]";

    @Step("Get movie title")
    public String getMovieTitle() {
        return $("[data-testid=\"hero__primary-text\"]")
                .getText();
    }

    @Step("Get top cast count")
    public int getTopCastCount() {
        return $$("[data-testid='title-cast-item']")
                .size();
    }

    @Step("Get the name of the cast member no. {numberInList}")
    public String getNameOfCastMemberByNumber(int numberInList) {
        return $$(CAST_ITEM_ACTOR)
                .get(numberInList - 1).getText();
    }

    @Step("Click on the cast member with name: {castName}")
    public ImdbCastMemberPage clickOnCastMemberByName(String castName) {
        SelenideElement element = $$(CAST_ITEM_ACTOR)
                .findBy(text(castName));
        log.info("Trying to click on cast member by name {}", castName);
        executeJavaScript("arguments[0].scrollIntoView({block: 'center'});", element);
        //I feel like here I should explain why I jumped into JavaScript -
        //so problem with methods like scrollTo() was that test was flaky. Out of 100
        //times it ran, 15 would fail just because scroll wasn't... scrolling low enough.
        element.shouldBe(visible).click();
        return new ImdbCastMemberPage();
    }

}
