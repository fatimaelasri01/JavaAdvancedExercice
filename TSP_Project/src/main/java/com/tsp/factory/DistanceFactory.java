package com.tsp.factory;

import com.tsp.calculeDistance.DistanceManager;
import com.tsp.calculeDistance.EuclideanDistance;
import com.tsp.calculeDistance.MatrixDistance;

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
