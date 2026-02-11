package com.tsp.strategy;

import java.util.List;

import com.tsp.model.City;
import com.tsp.model.Route;

import calculeDistance.DistanceManager;

public interface TSPSolver {
    Route solve(List<City> cities, DistanceManager distanceManager);
}
