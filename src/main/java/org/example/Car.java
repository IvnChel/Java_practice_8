package org.example;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/** Автомобиль: в массу входят пассажиры. */
public class Car extends Body {
    private final int passengers;
    private final double passengerMass;

    @JsonCreator
    public Car(@JsonProperty("name") String name,
               @JsonProperty("mass") double mass,
               @JsonProperty("speed") double speed,
               @JsonProperty("passengers") int passengers,
               @JsonProperty("passengerMass") double passengerMass) {
        super(name, mass, speed);
        if (passengers < 0) {
            throw new IllegalArgumentException("Число пассажиров не может быть отрицательным");
        }
        if (!Double.isFinite(passengerMass) || passengerMass <= 0) {
            throw new IllegalArgumentException("Масса пассажира должна быть больше нуля");
        }
        this.passengers = passengers;
        this.passengerMass = passengerMass;
    }

    public int getPassengers() { return passengers; }
    public double getPassengerMass() { return passengerMass; }

    @Override
    public double kineticEnergy() {
        double total = getMass() + passengers * passengerMass;
        return total * getSpeed() * getSpeed() / 2.0;
    }

    @Override
    public String toString() {
        return String.format("Car{name='%s', mass=%.2f кг, speed=%.2f м/с, passengers=%d, passengerMass=%.2f кг}",
                getName(), getMass(), getSpeed(), passengers, passengerMass);
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && passengers == ((Car) o).passengers
                && Double.compare(passengerMass, ((Car) o).passengerMass) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), passengers, passengerMass);
    }
}
