package com.tsp.strategy;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import com.tsp.model.Route;
import com.tsp.service.RouteService;
import com.tsp.model.City;
import com.tsp.calculeDistance.DistanceManager;
import com.tsp.config.TabuSearchConfig;

public class TabuSearchStrategy implements TSPSolver {

    record RouteInfo(List<City> route, String move, double distance) {}

    @Override
    public Route solve(List<City> cities, DistanceManager distanceManager) {
        List<City> currentSol = new ArrayList<>(cities), bestSol = new ArrayList<>(cities);
        Map<String, Integer> tabuList = new HashMap<>();
        TabuSearchConfig config = TabuSearchConfig.getInstance();

        System.out.println("Starting Tabu Search with max iterations: " + config.getMaxIterations() + " and tabu duration: " + config.getDureeTabu());
        System.out.println("Initial solution: " + RouteService.routeToString(currentSol) + " with distance: " + RouteService.calculateRouteDistance(currentSol, distanceManager));
        System.out.println("----------------------------------------");

        for (int iter = 0; iter < config.getMaxIterations(); iter++) {
            List<RouteInfo> neighbors = generateNeighbors(currentSol, distanceManager);
            List<RouteInfo> sortedNeighbors = sortedByDistance(neighbors);
            List<City> bestNeighbor = null;
            double bestSolDistance = RouteService.calculateRouteDistance(bestSol, distanceManager);
            for (RouteInfo neighbor : sortedNeighbors) {
                if (!tabuList.containsKey(neighbor.move()) || neighbor.distance() < bestSolDistance) {
                    bestNeighbor = neighbor.route();
                    System.out.println("Iteration " + (iter + 1) + ": move (" + neighbor.move() + ") | " + RouteService.routeToString(bestNeighbor) + " | distance: " + neighbor.distance());
                    tabuList.put(neighbor.move(), iter + config.getDureeTabu());
                    break;
                }
            }
            if (bestNeighbor != null) {
                currentSol = bestNeighbor;
                if (RouteService.calculateRouteDistance(currentSol, distanceManager) < bestSolDistance) {
                    bestSol = new ArrayList<>(currentSol);
                }
                int currentIter = iter;
                /* 
                !! cause ConcurrentModificationException
                tabuList.forEach((mv, exp) -> {                 
                    if (exp <= currentIter) {
                        tabuList.remove(mv);
                    }
                });
                */
                Iterator<Map.Entry<String, Integer>> iterator = tabuList.entrySet().iterator();
                while (iterator.hasNext()) {
                    Map.Entry<String, Integer> entry = iterator.next();
                    if(entry.getValue() <= currentIter) {
                        iterator.remove();
                    }
                }
            }
        }
        return new Route(bestSol);
    }
    
    private List<RouteInfo> generateNeighbors(List<City> route, DistanceManager distanceManager) {
        List<RouteInfo> neighbors = new ArrayList<>();
        String move;
        for (int i = 1; i < route.size() - 1; i++) {
            List<City> neighbor = new ArrayList<>(route);
            City temp = neighbor.get(i);
            neighbor.set(i, neighbor.get(i + 1));
            neighbor.set(i + 1, temp);
            move = generateMove(neighbor.get(i).getName(), neighbor.get(i + 1).getName());
            neighbors.add(new RouteInfo(neighbor, move, RouteService.calculateRouteDistance(neighbor, distanceManager)));
        }
        return neighbors;
    }

    private String generateMove(String city1, String city2) {
        return city1.compareTo(city2) < 0 ? city1 + "-" + city2 : city2 + "-" + city1;
    }

    private List<RouteInfo> sortedByDistance(List<RouteInfo> neighbors) {
        neighbors.sort((a, b) -> Double.compare(
            a.distance(), b.distance()
        ));
        return neighbors;
    }
}
