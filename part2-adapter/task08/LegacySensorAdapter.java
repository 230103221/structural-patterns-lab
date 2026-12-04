public class LegacySensorAdapter implements WeatherDisplay {
    private static final double MPH_TO_KMH = 1.60934;
    private final FahrenheitWeatherStation legacyStation;

    public LegacySensorAdapter(FahrenheitWeatherStation legacyStation) {
        this.legacyStation = legacyStation;
    }

    @Override
    public double getTemperatureCelsius() {
        return (legacyStation.readTempFahrenheit() - 32.0) * 5.0 / 9.0;
    }

    @Override
    public double getWindSpeedKmh() {
        return legacyStation.readWindSpeedMph() * MPH_TO_KMH;
    }
}