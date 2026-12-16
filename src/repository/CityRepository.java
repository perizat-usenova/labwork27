package repository;

import model.City;

import java.util.ArrayList;

public class CityRepository {

    private ArrayList<City> cities = new ArrayList<>();

    public void addCity(City city) {
        try {
            if (city == null) {
                throw new IllegalArgumentException("Город не может быть пустым");
            }

            cities.add(city);

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при добавлении города: " + e.getMessage());
        }
    }

    public void removeCity(City city) {
        try {
            if (city == null) {
                throw new IllegalArgumentException("Город не может быть пустым");
            }

            if (!cities.remove(city)) {
                throw new IllegalArgumentException("Такой город не найден");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при удалении города: " + e.getMessage());
        }
    }

    public City findCity(String cityName) {
        try {
            if (cityName == null || cityName.isBlank()) {
                throw new IllegalArgumentException("Название города не может быть пустым");
            }

            for (City city : cities) {
                if (city.getName().equalsIgnoreCase(cityName)) {
                    return city;
                }
            }

            throw new IllegalArgumentException("Город не найден: " + cityName);

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при поиске города: " + e.getMessage());
            return null;
        }
    }

    public ArrayList<City> getAllCities() {
        return new ArrayList<>(cities);
    }
}