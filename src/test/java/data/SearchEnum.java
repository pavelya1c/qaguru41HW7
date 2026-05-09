package data;

public enum SearchEnum {

    Excursions("Экскурсии"),
    Transfers("Трансферы"),
    Certificates("Сертификаты"),
    Yachtrent("Яхты"),
    Insurances("Страхование"),
    Airportservices("В аэропорту"),
    Onboardservice("На борту самолета"),
    Hotelservices("В отеле");


    public final String description;

    SearchEnum(String description) {
        this.description = description;
    }



}
