package com.tsp.factory;

import org.junit.jupiter.api.*;

import com.tsp.calculeDistance.DistanceManager;
import com.tsp.calculeDistance.EuclideanDistance;
import com.tsp.calculeDistance.MatrixDistance;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Paths;

public class DistanceFactoryTest {

    @Test
    public void testGetEuclideanDistance() {
        try {
            DistanceManager euclidean = DistanceFactory.getDistanceManager("euclidean", null);
            assertTrue(euclidean instanceof EuclideanDistance);

            System.out.println("Successfully created EuclideanDistance instance.");
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    @Test
    public void testGetMatrixDistance() {
        try {
        String fileName = Paths.get(getClass().getClassLoader()
                .getResource("matrixData.txt").toURI()).toString();

        DistanceManager matrix = DistanceFactory.getDistanceManager("file", fileName);
        assertTrue(matrix instanceof MatrixDistance);

        System.out.println("Successfully created MatrixDistance instance with file: " + fileName);
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    @Test
    public void testGetInvalidDistance() {
        try {
            DistanceFactory.getDistanceManager("invalid", null);
            fail("Expected IllegalArgumentException for invalid distance type");

            System.out.println("Testing invalid distance type should have thrown an exception.");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid distance type: invalid", e.getMessage());

            System.out.println("Successfully caught expected exception for invalid distance type.");
        }
    }
    
}
