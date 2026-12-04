public class FahrenheitWeatherStation {
    private final double tempFahrenheit;
    private final double windMph;

    public FahrenheitWeatherStation(double tempFahrenheit, double windMph) {
        this.tempFahrenheit = tempFahrenheit;
        this.windMph = windMph;
    }

    public double readTempFahrenheit() {
        return tempFahrenheit;
    }

    public double readWindSpeedMph() {
        return windMph;
    }
}