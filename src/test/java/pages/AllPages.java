package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;


import java.time.Duration;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class AllPages {

    private SelenideElement countryInput = $$(".v-departure__pinput").get(0);
    private SelenideElement countryList = $("div.v-departure__body");
    private SelenideElement cityInput = $("div#city-excursions-field-input");
    private SelenideElement calendarInput =  $("#calendar__mobile.calendar");
    private SelenideElement calendarRightInput = $(".calendar-popup__arrow-right");
    private SelenideElement calendarPage = $(".calendar-popup");
    private SelenideElement buttonSearch = $("button.v-search-button");


    public AllPages clickCountry () {
        countryInput.shouldBe(Condition.visible).click();
        return this;
    }

    public AllPages clickCity () {
        cityInput.shouldBe(Condition.visible, Duration.ofSeconds(10)).click();
        return this;
    }

    public AllPages selectCountry (String value) {
        countryList.$(byText(value)).click();
        return this;
    }


    public AllPages selectCity (String city) {
        $("#city-excursions-field").$(byText(city)).click();
        return this;
    }

    public AllPages openCalendar () {
        calendarInput.shouldBe(Condition.visible).click();
        return this;
    }

    public AllPages clickCalendarRight () {
        calendarRightInput.shouldBe(Condition.visible).click();
        return this;
    }

    public AllPages selectCalendarDate (String value) {
        calendarPage.$(byText(value)).click();
        return this;
    }

    public AllPages clickSearchButton () {
        buttonSearch.click();
        return this;
    }



}

