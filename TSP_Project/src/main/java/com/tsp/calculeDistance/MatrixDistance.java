package com.tsp.calculeDistance;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

import com.tsp.model.City;
import com.tsp.service.CityService;

public class MatrixDistance implements DistanceManager {
    private List<City> cities;
    private double[][] distanceMatrix;

    public MatrixDistance(Object data) {
        String fileName = (String) data;
        try {         
            Scanner scanner = new Scanner(new File(fileName));
            cities = new ArrayList<>();
            if (scanner.hasNextLine()) {
                String[] cityNames = scanner.nextLine().split(" ");
                for (String name : cityNames) {
                    cities.add(new City(name));
                }
            }
            int size = cities.size();
            distanceMatrix = new double[size][size];
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (scanner.hasNextDouble()) {
                        distanceMatrix[i][j] = scanner.nextDouble();
                    } else {
                        throw new IllegalArgumentException("Invalid distance value in file: " + fileName);
                    }
                }
            }
            scanner.close();
        }catch (FileNotFoundException e) {
            throw new IllegalArgumentException("File not found: " + fileName);
        }
    }

    @Override
    public double calculateDistance(City city1, City city2) {
        return CityService.matrixDistance(city1, city2, cities, distanceMatrix);
    }   
}
