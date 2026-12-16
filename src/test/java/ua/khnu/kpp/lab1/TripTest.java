package ua.khnu.kpp.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TripTest {
    private static final double EPSILON = 1e-9;

    @Test
    void calculatesControlValues() {
        Trip trip = new Trip(420, 31.5, 59.9);

        assertEquals(7.5, trip.fuelConsumptionPer100Km(), EPSILON);
        assertEquals(1886.85, trip.totalFuelCost(), EPSILON);
        assertEquals(449.25, trip.costPer100Km(), EPSILON);
    }

    @Test
    void calculatesAnotherValidTrip() {
        Trip trip = new Trip(200, 20, 50);

        assertEquals(10.0, trip.fuelConsumptionPer100Km(), EPSILON);
        assertEquals(1000.0, trip.totalFuelCost(), EPSILON);
        assertEquals(500.0, trip.costPer100Km(), EPSILON);
    }

    @Test
    void rejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class,
                () -> new Trip(0, 1, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new Trip(1, -1, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new Trip(1, 1, Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> new Trip(1, Double.POSITIVE_INFINITY, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new Trip(1, 1, 0));
    }
}