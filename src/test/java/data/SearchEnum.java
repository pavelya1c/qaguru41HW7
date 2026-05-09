package data;

public enum SearchEnum {

    Excursions("Экскурсии"),
    Transfers("Трансферы"),
    Certificates("Сертификаты"),
    Yachtrent("Яхты"),
    Insurances("Страхование"),
    Airportservices("В аэропорту");



    public final String description;

    SearchEnum(String description) {
        this.description = description;
    }



}
