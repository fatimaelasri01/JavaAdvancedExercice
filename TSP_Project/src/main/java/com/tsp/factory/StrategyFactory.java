package com.tsp.factory;

import com.tsp.strategy.TSPSolver;

public class StrategyFactory {
    public static TSPSolver getStrategy(String strategy) {
        switch (strategy.toLowerCase()) {
            case "greedy":
                return new com.tsp.strategy.GreedyStrategy();
            case "tabu":
                return new com.tsp.strategy.TabuSearchStrategy();
            default:
                throw new IllegalArgumentException("Unknown strategy: " + strategy);
        }
    }
}
