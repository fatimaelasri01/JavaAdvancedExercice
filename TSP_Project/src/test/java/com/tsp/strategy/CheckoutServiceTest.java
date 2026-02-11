package com.tsp.strategy;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.tsp.calculeDistance.DistanceManager;
import com.tsp.factory.DistanceFactory;
import com.tsp.factory.StrategyFactory;
import com.tsp.model.City;
import com.tsp.model.Route;
import com.tsp.service.RouteService;

public class CheckoutServiceTest {

    @Test
    public void testSolveTSP() {
        try {
            /* 
            DistanceManager dm = DistanceFactory.getDistanceManager("euclidean", null);
            List<City> cities = Arrays.asList(
                new City("A", 10, 20),
                new City("B", 15, 40),
                new City("C", 17, 13),
                new City("D", 20, 11),
                new City("E", 35, 51),
                new City("F", 65, 15)
            );

            TSPSolver tspSolver = new TabuSearchStrategy();
            CheckoutService checkoutService = new CheckoutService(tspSolver);

            Route route = checkoutService.solveTSP(cities, dm);
            double totalDistance = RouteService.calculateRouteDistance(route.getCities(), dm);
            System.out.println("Best route: " + RouteService.routeToString(route.getCities()) + " with distance: " + totalDistance);
            assertEquals("A -> B -> C -> D -> F -> E -> A", RouteService.routeToString(route.getCities()));
            */
            System.out.println("Testing CheckoutService with Tabu Search Strategy:");
            DistanceManager dm = DistanceFactory.getDistanceManager("euclidean", null);
            List<City> cities = Arrays.asList(
                new City("A", 10, 20),
                new City("B", 15, 40),
                new City("C", 17, 13),
                new City("D", 20, 11),
                new City("E", 35, 51),
                new City("F", 65, 15)
            );
            CheckoutService checkoutService = new CheckoutService();
            Route route = checkoutService.solveTSP(cities, dm, "tabu");
            double totalDistance = RouteService.calculateRouteDistance(route.getCities(), dm);
            System.out.println("Best route: " + RouteService.routeToString(route.getCities()) + " with distance: " + totalDistance);

            assertEquals("A -> B -> C -> D -> F -> E -> A", RouteService.routeToString(route.getCities()));
        } catch (Exception e) {
            fail("Exception :" + e.getMessage());
        }
        
    }
    
}
