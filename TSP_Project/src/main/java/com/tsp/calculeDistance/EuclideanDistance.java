package com.tsp.calculeDistance;

import com.tsp.model.City;
import com.tsp.service.CityService;

public class EuclideanDistance implements DistanceManager {
    @Override
    public double calculateDistance(City city1, City city2) {
        return CityService.euclideanDistance(city1, city2);
    }   
}
