
import data.SearchEnum;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import pages.AllPages;
import testData.TestData;

import java.util.List;
import java.util.stream.Stream;

import static com.codeborne.selenide.CollectionCondition.texts;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static utils.RandomUtils.getRandomCity;

public class ParamTests extends TestBase {
    AllPages allPages = new AllPages();
    TestData testData = new TestData();

    @ParameterizedTest(name = "Выполнение поиска экскурсий по {0} с выбором случайного города и даты")
    @ValueSource(strings = {
            "Россия",
            "Египет",

    })
    public void succesfullSearchExcursionsTestWithRandomCity(String value) {

        String randomCity = getRandomCity(value);

        open("/searchexcursions");
        allPages.clickCountry()
                .selectCountry(value);
                sleep(2000);
        allPages.clickCity()
                .selectCity(randomCity)
                .openCalendar()
                .clickCalendarRight()
                .clickCalendarRight()
                .clickCalendarRight()
                .clickCalendarRight()
                .selectCalendarDate(testData.randomDay)
                .clickSearchButton();

    }


    @ParameterizedTest(name = "Выполнение поиска со страной {0} и городом {1}")
    @CsvSource({
            "Россия, Санкт-Петербург",
            "Россия, Калининград",
            "Египет, Хургада"
    })
    public void succesfullSearchExcursionsTestWithCustomCity(String Country, String City) {
        open("/searchexcursions");
        allPages.clickCountry()
                .selectCountry(Country);
        sleep(2000);
        allPages.clickCity()
                .selectCity(City)
                .openCalendar()
                .clickCalendarRight()
                .clickCalendarRight()
                .clickCalendarRight()
                .clickCalendarRight()
                .selectCalendarDate(testData.randomDay)
                .clickSearchButton();

    }


    static Stream<Arguments> verifyH1TextForDifferentServicesTest() {
        return Stream.of(
                Arguments.of(SearchEnum.Excursions, List.of("Незабываемые впечатления навсегда!")),
                Arguments.of(SearchEnum.Transfers, List.of("Подберем для вас такой трансфер, какой захотите")),
                Arguments.of(SearchEnum.Certificates, List.of("Электронный подарочный сертификат")),
                Arguments.of(SearchEnum.Yachtrent, List.of("Превратите путешествие")),
                Arguments.of(SearchEnum.Insurances, List.of("Расширенное страхование")),
                Arguments.of(SearchEnum.Airportservices, List.of("Услуги в аэропорту"))
//                Arguments.of(SearchEnum.Onboardservice, List.of("Услуги на борту самолета")),
//                Arguments.of(SearchEnum.Hotelservices, List.of("Устроить праздник в отпуске"))
        );
    }

    @ParameterizedTest(name = "Проверка корректности отображения текста в блоке h1 {1} на странице {0}")
    @MethodSource
    public void verifyH1TextForDifferentServicesTest(SearchEnum searchEnum, List<String> expectedText) {
        open("/searchexcursions");
        $(byText(searchEnum.description)).click();
        $$("h1").shouldHave(texts(expectedText));


    }



    @Test
    public void fsSite2() {
        open("/searchexcursions");
        $(byText("Экскурсии")).click();
        $$("h1").shouldHave(texts("Незабываемые впечатления навсегда!"));


    }






//    public static void main(String[] args){
//        System.out.println(SearchEnum.EXCURSIONS.description);
//        System.out.println(SearchEnum.TRANSFERS.description);
//    }




//    @ParameterizedTest
//    public void displayTest(){
//        open("/searchexcursions");
//        $(.links__link).$
//
//    }

}
