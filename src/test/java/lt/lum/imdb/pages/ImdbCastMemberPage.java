package lt.lum.imdb.pages;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class ImdbCastMemberPage {

    @Step("Get cast member name")
    public String getCastMemberName() {
        return $("[data-testid='hero__primary-text']")
                .getText();
    }

}
