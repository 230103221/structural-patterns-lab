public class Main {
    public static void main(String[] args) {
        // Старая метеостанция отдает 77°F и 15 миль/ч
        FahrenheitWeatherStation legacySensor = new FahrenheitWeatherStation(77.0, 15.0);

        // Оборачиваем её в адаптер для современного дашборда
        WeatherDisplay adaptedSensor = new LegacySensorAdapter(legacySensor);

        WeatherDashboard dashboard = new WeatherDashboard();
        dashboard.render(adaptedSensor);
    }
}