// Zadanie 3
// Zrefaktoryzuj interfejs tak, aby klasy implementowały tylko metody,
// których naprawdę potrzebują.
// Podziel interfejs na mniejsze, np. Switchable, MusicPlayer, TemperatureController.

interface SmartDevice {
    void turnOn();
    void turnOff();
    void playMusic();
    void setTemperature(int temperature);
}

class SmartLamp implements SmartDevice {
    public void turnOn() {
        System.out.println("Lampa włączona");
    }

    public void turnOff() {
        System.out.println("Lampa wyłączona");
    }

    public void playMusic() {
        throw new UnsupportedOperationException("Lampa nie odtwarza muzyki");
    }

    public void setTemperature(int temperature) {
        throw new UnsupportedOperationException("Lampa nie steruje temperaturą");
    }
}

class SmartSpeaker implements SmartDevice {
    public void turnOn() {
        System.out.println("Głośnik włączony");
    }

    public void turnOff() {
        System.out.println("Głośnik wyłączony");
    }

    public void playMusic() {
        System.out.println("Odtwarzanie muzyki");
    }

    public void setTemperature(int temperature) {
        throw new UnsupportedOperationException("Głośnik nie steruje temperaturą");
    }
}

class SmartThermostat implements SmartDevice {
    public void turnOn() {
        System.out.println("Termostat włączony");
    }

    public void turnOff() {
        System.out.println("Termostat wyłączony");
    }

    public void playMusic() {
        throw new UnsupportedOperationException("Termostat nie odtwarza muzyki");
    }

    public void setTemperature(int temperature) {
        System.out.println("Ustawiono temperaturę: " + temperature);
    }
}