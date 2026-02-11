package com.tsp.strategy;

import java.util.List;

import com.tsp.calculeDistance.DistanceManager;
import com.tsp.model.City;
import com.tsp.model.Route;

public interface TSPSolver {
    Route solve(List<City> cities, DistanceManager distanceManager);
}
