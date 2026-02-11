package com.tsp.model;

import java.util.List;

public class Route {
    private List<City> cities; 

    public Route(List<City> cities) {
        this.cities = cities;
    }

    public List<City> getCities() {
        return cities;
    }
}
