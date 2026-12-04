public class WeatherDashboard {
    public void render(WeatherDisplay display) {
        System.out.printf("Dashboard Reading -> Temp: %.1f °C | Wind: %.2f km/h%n",
                display.getTemperatureCelsius(),
                display.getWindSpeedKmh());
    }
}