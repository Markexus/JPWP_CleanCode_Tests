## Zadanie 1

Plik zadania: [zad1.java](./cleanCode/zad1.java)

Zrefaktoryzuj kod tak, aby LoginService nie odpowiadał za wszystko naraz. Wydziel osobne klasy, np. EmailValidator, UserRepository, PasswordVerifier, SessionService oraz LoginLogger.

## Zadanie 2

Plik zadania: [zad2.java](./cleanCode/zad2.java)

Zrefaktoryzuj kod tak, aby dodanie nowego typu klienta nie wymagało edycji DiscountService.Użyj interfejsu DiscountPolicy i osobnych klas, np. StudentDiscount, SeniorDiscount, VipDiscount.

## Zadanie 3

Plik zadania: [zad3.java](./cleanCode/zad3.java)


Zrefaktoryzuj interfejs tak, aby klasy implementowały tylko metody, których naprawdę potrzebują. Podziel interfejs na mniejsze, np. Switchable, MusicPlayer, TemperatureController.

## Zadanie 4

Plik zadania: [PriceCalculator.java](./src/main/java/PriceCalculator.java)
Napisz test jednostkowy dla poniższej metody. Użyj struktury given-when-then. Sprawdź poprawność działania metody w każdym przypadku.

## Zadanie 5

Plik zadania: [WeatherService.java](./src/main/java/WeatherService.java)

Klasa WeatherService wykorzystuje obiekt implementujący interfejs WeatherClient do pobierania danych pogodowych. Napisz test jednostkowy, w którym wykorzystując bibliotekę Mockito, sprawdzisz, czy rzeczywiście nastąpiło wywołanie metody getTemperature(). Dodatkowo, używając when(), spraw aby metoda getTemperature() zwróciła przykładową temperaturę, a następnie zweryfikuj poprawność danych zwracanych przez metodę isHeatAlert().