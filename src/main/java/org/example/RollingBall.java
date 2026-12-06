package org.example;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/** Катящийся сплошной шар: учитывается энергия вращения. */
public class RollingBall extends Body {
    private final double radius;

    @JsonCreator
    public RollingBall(@JsonProperty("name") String name,
                       @JsonProperty("mass") double mass,
                       @JsonProperty("speed") double speed,
                       @JsonProperty("radius") double radius) {
        super(name, mass, speed);
        if (!Double.isFinite(radius) || radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть строго больше нуля");
        }
        this.radius = radius;
    }

    public double getRadius() { return radius; }

    // Сплошной шар без проскальзывания: E = m*v^2/2 + I*w^2/2 = 0.7 * m * v^2.
    @Override
    public double kineticEnergy() {
        return 0.7 * getMass() * getSpeed() * getSpeed();
    }

    @Override
    public String toString() {
        return String.format("RollingBall{name='%s', mass=%.2f кг, speed=%.2f м/с, radius=%.2f м}",
                getName(), getMass(), getSpeed(), radius);
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && Double.compare(radius, ((RollingBall) o).radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), radius);
    }
}
