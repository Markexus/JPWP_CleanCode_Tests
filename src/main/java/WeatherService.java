public class WeatherService {

    // Zadanie 5
    // Klasa WeatherService wykorzystuje obiekt implementujący interfejs
    // WeatherClient do pobierania danych pogodowych.
    // Napisz test jednostkowy, w którym wykorzystując bibliotekę Mockito,
    // sprawdzisz, czy rzeczywiście nastąpiło wywołanie metody getTemperature().
    // Dodatkowo, używając when(), spraw aby metoda getTemperature() zwróciła
    // przykładową temperaturę, a następnie zweryfikuj poprawność danych
    // zwracanych przez metodę isHeatAlert().

    private final WeatherClient client;
    private final double alertThreshold;

    public WeatherService(WeatherClient client, double alertThreshold) {
        this.client = client;
        this.alertThreshold = alertThreshold;
    }

    public boolean isHeatAlert(String city) {
        double temp = client.getTemperature(city);
        return temp >= alertThreshold;
    }
}
