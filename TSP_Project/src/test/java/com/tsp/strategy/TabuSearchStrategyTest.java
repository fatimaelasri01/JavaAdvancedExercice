package com.tsp.strategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.nio.file.Paths;

import org.junit.jupiter.api.Test;

import com.tsp.calculeDistance.DistanceManager;
import com.tsp.factory.DistanceFactory;
import com.tsp.model.City;
import com.tsp.model.Route;
import com.tsp.service.RouteService;

public class TabuSearchStrategyTest {

    @Test
    public void testSolveWithMatrix() {
        try {
            System.out.println("Testing Tabu Search with Matrix distance:");
            String fileName = Paths.get(getClass().getClassLoader()
            .getResource("matrixData.txt").toURI()).toString();
            DistanceManager distanceManager = DistanceFactory.getDistanceManager("file", fileName);
            TabuSearchStrategy tabuSearchStrategy = new TabuSearchStrategy();
            
            Scanner scanner = new Scanner(new File(fileName));
            List<City> cities = new ArrayList<>();
            if (scanner.hasNextLine()) {
                String[] cityNames = scanner.nextLine().split(" ");
                for (String name : cityNames) {
                    cities.add(new City(name));
                }
            }
            scanner.close();

            Route solution = tabuSearchStrategy.solve(cities, distanceManager);
            double totalDistance = RouteService.calculateRouteDistance(solution.getCities(), distanceManager);
            System.out.println("\n----------------------------------------");
            System.out.println("Final result for Tabu Search Strategy:");
            System.out.println("Best route: " + RouteService.routeToString(solution.getCities()) + " with distance: " + totalDistance);
            System.out.println("\n----------------------------------------");
            assertEquals("A -> B -> C -> D -> E -> G -> F -> A", RouteService.routeToString(solution.getCities()));
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }
    
    @Test
    public void testSolveWithEuclidean() {
        try {
            System.out.println("Testing Tabu Search with Euclidean distance:");
            DistanceManager distanceManager = DistanceFactory.getDistanceManager("euclidean", null);
            TabuSearchStrategy tabuSearchStrategy = new TabuSearchStrategy();
            List<City> cities = List.of(
                new City("A", 10, 20),
                new City("B", 15, 40),
                new City("C", 17, 13),
                new City("D", 20, 11),
                new City("E", 35, 51),
                new City("F", 65, 15)
            );
            Route solution = tabuSearchStrategy.solve(cities, distanceManager);
            double totalDistance = RouteService.calculateRouteDistance(solution.getCities(), distanceManager);
            System.out.println("\n----------------------------------------");
            System.out.println("Final result:");
            System.out.println("Best route: " + RouteService.routeToString(solution.getCities()) + " with distance: " + totalDistance);
            assertNotNull(solution);
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }
}
