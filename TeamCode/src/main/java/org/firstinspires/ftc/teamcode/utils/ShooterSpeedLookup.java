package org.firstinspires.ftc.teamcode.utils;

import java.util.*;

public class ShooterSpeedLookup {

    // Lookup table: distance → [shooter1Speed, shooter2Speed]
    private static final TreeMap<Double, double[]> lookupTable = new TreeMap<>();

    static {
        // TO-DO: Determine distances and speeds
        lookupTable.put(1.0, new double[]{10.0, 12.0});
        lookupTable.put(2.0, new double[]{15.0, 18.0});
        lookupTable.put(3.0, new double[]{20.0, 24.0});
        lookupTable.put(4.0, new double[]{25.0, 30.0});
        lookupTable.put(5.0, new double[]{30.0, 36.0});
    }

    /**
     * Returns a list [shooter1Speed, shooter2Speed] for a given distance.
     * Performs linear interpolation if the distance is not in the table.
     */
    public static List<Double> getShooterSpeeds(double distance) {
        // Exact match
        if (lookupTable.containsKey(distance)) {
            double[] speeds = lookupTable.get(distance);
            return Arrays.asList(speeds[0], speeds[1]);
        }

        // Find nearest lower and higher entries
        Map.Entry<Double, double[]> lower = lookupTable.floorEntry(distance);
        Map.Entry<Double, double[]> higher = lookupTable.ceilingEntry(distance);

        // Handle values outside known range (clamp to nearest)
        if (lower == null) return Arrays.asList(higher.getValue()[0], higher.getValue()[1]);
        if (higher == null) return Arrays.asList(lower.getValue()[0], lower.getValue()[1]);

        // Interpolate linearly
        double x0 = lower.getKey();
        double x1 = higher.getKey();
        double t = (distance - x0) / (x1 - x0);

        double s1 = lower.getValue()[0] + t * (higher.getValue()[0] - lower.getValue()[0]);
        double s2 = lower.getValue()[1] + t * (higher.getValue()[1] - lower.getValue()[1]);

        return Arrays.asList(s1, s2);
    }

    /**
     * Adds or updates an entry in the lookup table.
     */
    public static void addLookupValue(double distance, double shooter1Speed, double shooter2Speed) {
        lookupTable.put(distance, new double[]{shooter1Speed, shooter2Speed});
    }
}

