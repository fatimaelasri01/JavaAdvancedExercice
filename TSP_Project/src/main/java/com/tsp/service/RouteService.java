package com.tsp.service;

import com.tsp.calculeDistance.DistanceManager;
import com.tsp.model.City;

import java.util.List;

public class RouteService {

    public static String routeToString(List<City> cities) {
        StringBuilder sb = new StringBuilder();
        for (City city : cities) {
            sb.append(city.getName()).append(" -> ");
        }
        sb.append(cities.get(0).getName());
        return sb.toString();
    }

    public static double calculateRouteDistance(List<City> cities, DistanceManager distanceManager) {
        double totalDistance = 0.0;
        for (int i = 0; i < cities.size() - 1; i++) {
            totalDistance += distanceManager.calculateDistance(cities.get(i), cities.get(i + 1));
        }
        totalDistance += distanceManager.calculateDistance(cities.get(cities.size() - 1), cities.get(0));
        return totalDistance;
    }
    
}
