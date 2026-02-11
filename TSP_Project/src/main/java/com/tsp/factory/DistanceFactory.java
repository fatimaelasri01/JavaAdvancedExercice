package com.tsp.factory;

import calculeDistance.DistanceManager;
import calculeDistance.EuclideanDistance;
import calculeDistance.MatrixDistance;

public class DistanceFactory {
    public static DistanceManager getDistanceManager(String type, Object data) {
        if (type.equalsIgnoreCase("euclidean")) {
            return new EuclideanDistance();
        } else if (type.equalsIgnoreCase("file")) {
            return new MatrixDistance(data);
        } else {
            throw new IllegalArgumentException("Invalid distance type: " + type);
        }
    }
}
