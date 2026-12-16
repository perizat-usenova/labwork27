
package util;

import com.google.gson.Gson;
import model.City;
import model.Event;
import repository.CityRepository;
import repository.EventRepository;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class FillUtil {

    private static Gson gson = new Gson();

    public static void fillCities(CityRepository cityRepository) {
        try {
            String json = Files.readString(
                    Path.of("src/data/cities.json")
            );

            Type type = new TypeToken<ArrayList<City>>() {}.getType();

            ArrayList<City> cities = gson.fromJson(json, type);

            for (City city : cities) {
                cityRepository.addCity(city);
            }

        } catch (IOException e) {
            System.out.println("Ошибка чтения городов: " + e.getMessage());
        }
    }

    public static void fillEvents(EventRepository eventRepository) {
        try {
            String json = Files.readString(
                    Path.of("src/data/events.json")
            );

            Type type = new TypeToken<ArrayList<Event>>() {}.getType();

            ArrayList<Event> events = gson.fromJson(json, type);

            for (Event event : events) {
                eventRepository.addEvent(event);
            }

        } catch (IOException e) {
            System.out.println("Ошибка чтения событий: " + e.getMessage());
        }
    }
}
