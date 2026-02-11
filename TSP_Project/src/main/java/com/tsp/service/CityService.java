package com.tsp.service;

import java.util.List;
import com.tsp.model.City;

public class CityService {

    public static double euclideanDistance(City city1, City city2) {
        double x, y;
        x =  city2.getX() - city1.getX();
        y = city2.getY() - city1.getY();

        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    public static double matrixDistance(City city1, City city2, List<City> cities, double[][] distanceMatrix) {
        try {         
            int city1Index = getCityIndex(cities, city1);
            int city2Index = getCityIndex(cities, city2);
            return distanceMatrix[city1Index][city2Index];
        }catch (Exception e) {
            throw new IllegalArgumentException("Error retrieving distance from matrix: " + e.getMessage());
        }
    }

    private static int getCityIndex(List<City> cities, City city) {
        try {
            for (int i = 0; i < cities.size(); i++) {
                if (cities.get(i).getName().equals(city.getName())) {
                    return i;
                }
            }
            return -1; 
            //return cities.indexOf(city);
        } catch (Exception e) {
            throw new IllegalArgumentException("City not found: " + city.getName());
        }
    }
}
