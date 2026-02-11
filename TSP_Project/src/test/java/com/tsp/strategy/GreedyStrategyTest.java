package com.tsp.strategy;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.tsp.calculeDistance.DistanceManager;
import com.tsp.factory.DistanceFactory;
import com.tsp.model.City;
import com.tsp.model.Route;
import com.tsp.service.RouteService;

public class GreedyStrategyTest {

    @Test
    public void testSolve() {
        try {
            String fileName = Paths.get(getClass().getClassLoader()
                .getResource("matrixData.txt").toURI()).toString();

            DistanceManager distanceManager = DistanceFactory.getDistanceManager("file", fileName);
            GreedyStrategy greedyStrategy = new GreedyStrategy();
        
            Scanner scanner = new Scanner(new File(fileName));
            List<City> cities = new ArrayList<>();
            if (scanner.hasNextLine()) {
                String[] cityNames = scanner.nextLine().split(" ");
                for (String name : cityNames) {
                    cities.add(new City(name));
                }
            }
            scanner.close();

            Route solution = greedyStrategy.solve(cities, distanceManager);
            double totalDistance = RouteService.calculateRouteDistance(solution.getCities(), distanceManager);
            System.out.println("\n----------------------------------------");
            System.out.println("Final result for Greedy Strategy:");
            System.out.println("Best route: " + RouteService.routeToString(solution.getCities()) + " with distance: " + totalDistance);
            System.out.println("\n----------------------------------------");
            
            //assertEquals("A -> B -> C -> D -> E -> G -> F -> A", RouteService.routeToString(solution.getCities()));
            assertNotNull(solution);
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }
    
}
