package com.tsp.strategy;

import java.util.List;

import com.tsp.calculeDistance.DistanceManager;
import com.tsp.factory.StrategyFactory;
import com.tsp.model.City;
import com.tsp.model.Route;

public class CheckoutService {
    /* 
    private TSPSolver solver;

    public CheckoutService(TSPSolver solver) {
        this.solver = solver;
    }

    public Route solveTSP(List<City> cities, DistanceManager distanceManager) {
        return solver.solve(cities, distanceManager);
    }
    */

    public Route solveTSP(List<City> cities, DistanceManager distanceManager, String strategy) {
        TSPSolver solver = StrategyFactory.getStrategy(strategy);
        return solver.solve(cities, distanceManager);
    }
    
}
