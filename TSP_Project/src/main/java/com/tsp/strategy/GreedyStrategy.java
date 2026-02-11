package com.tsp.strategy;

import java.util.ArrayList;
import java.util.List;

import com.tsp.calculeDistance.DistanceManager;
import com.tsp.model.City;
import com.tsp.model.Route;

public class GreedyStrategy implements TSPSolver {

    @Override
    public Route solve(List<City> cities, DistanceManager distanceManager) {

        List<City> unvisited = new ArrayList<>(cities);
        List<City> route = new ArrayList<>();

        City currentCity = unvisited.remove(0);
        route.add(currentCity);

        System.out.println("Starting Greedy Strategy");
        System.out.println("Initial city: " + currentCity.getName());

        while(!unvisited.isEmpty()) {
            City nearestCity = null;
            double minDistance = distanceManager.calculateDistance(currentCity, unvisited.get(0));
            for (City city : unvisited) {
                double distance = distanceManager.calculateDistance(currentCity, city);
                if (distance <= minDistance) {
                    minDistance = distance;
                    nearestCity = city;
                }
            }
            if(nearestCity != null) {
                System.out.println("Current city: " + currentCity.getName() + " | Nearest city: " + nearestCity.getName() + " | Distance: " + minDistance);
                currentCity = nearestCity;
                route.add(currentCity);
                unvisited.remove( nearestCity);
            }
        }        
        return new Route(route);
    }    
}
