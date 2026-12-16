package util;

import model.City;
import model.Event;
import model.Goods;
import repository.CityRepository;
import repository.EventRepository;
import repository.GoodsRepository;

import java.util.ArrayList;
import java.util.Random;

public class RandomGenerator {

    private Random random = new Random();

    private CityRepository cityRepository;
    private EventRepository eventRepository;
    private GoodsRepository goodsRepository;

    public RandomGenerator(CityRepository cityRepository,
                           EventRepository eventRepository,
                           GoodsRepository goodsRepository) {

        if (cityRepository == null || eventRepository == null || goodsRepository == null) {
            throw new IllegalArgumentException("Репозитории не могут быть пустыми");
        }

        this.cityRepository = cityRepository;
        this.eventRepository = eventRepository;
        this.goodsRepository = goodsRepository;
    }

    public City getRandomCity() {
        ArrayList<City> cities = cityRepository.getAllCities();

        if (cities.isEmpty()) {
            throw new IllegalStateException("Список городов пуст");
        }

        int index = random.nextInt(cities.size());
        return cities.get(index);
    }

    public Event getRandomEvent() {
        ArrayList<Event> events = eventRepository.getAllEvents();

        if (events.isEmpty()) {
            throw new IllegalStateException("Список событий пуст");
        }

        int index = random.nextInt(events.size());
        return events.get(index);
    }

    public Goods getRandomGoods() {
        ArrayList<Goods> goods = goodsRepository.getAllGoods();

        if (goods.isEmpty()) {
            throw new IllegalStateException("Список товаров пуст");
        }

        int index = random.nextInt(goods.size());
        return goods.get(index);
    }

    public int getRandomDistance() {
        return random.nextInt(51) + 50;
    }

    public int getRandomSpeed() {
        return random.nextInt(5) + 1;
    }
}