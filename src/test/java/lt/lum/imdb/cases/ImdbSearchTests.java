package lt.lum.imdb.cases;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import lt.lum.imdb.pages.ImdbCastMemberPage;
import lt.lum.imdb.pages.ImdbMainPage;
import lt.lum.imdb.pages.ImdbMoviePage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class ImdbSearchTests {

    private static final String SEARCH_KEYWORD = "QA";
    private static final int DROPDOWN_MOVIE_INDEX = 1;
    private static final int NO_OF_CAST_MEMBER = 3;

    @BeforeClass
    public void setup() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
    }

    @Epic("IMDB Regression")
    @Feature("Search and navigation")
    @Story("Navigate from search of title to cast member page")
    @Description("Automated test for IMDB website's search flow: enter title to search bar, select movie from dropdown list, verify title and cast, open cast member's page and verify their name")
    @Test(invocationCount = 10)
    public void searchForTitleAndNavigateToCastMemberPage() {
        ImdbMainPage mainPage = new ImdbMainPage();

        mainPage.openMainImdbPage()
                .searchForString(SEARCH_KEYWORD);
        String movieTitle = mainPage.getDropdownTitleByNumber(DROPDOWN_MOVIE_INDEX);
        ImdbMoviePage moviePage = mainPage.clickDropdownMovieByTitle(movieTitle);

        Assert.assertEquals(moviePage.getMovieTitle(), movieTitle, "Movie title is incorrect.");
        Assert.assertTrue(moviePage.getTopCastCount() > NO_OF_CAST_MEMBER, "There are fewer top cast members.");

        String castName = moviePage.getNameOfCastMemberByNumber(NO_OF_CAST_MEMBER);
        ImdbCastMemberPage castMemberPage = moviePage.clickOnCastMemberByName(castName);

        Assert.assertEquals(castMemberPage.getCastMemberName(), castName, "Cast member name mismatch");
    }

}
