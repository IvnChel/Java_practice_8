package org.example;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.util.Objects;

/**
 * Базовое тело: E = m * v^2 / 2.
 * Аннотации Jackson записывают в JSON поле "type", по которому при чтении
 * восстанавливается нужный подкласс (Car или RollingBall).
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type",
        defaultImpl = Body.class)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Body.class, name = "body"),
        @JsonSubTypes.Type(value = Car.class, name = "car"),
        @JsonSubTypes.Type(value = RollingBall.class, name = "ball")
})
public class Body {
    private final String name;
    private final double mass;
    private final double speed;

    @JsonCreator
    public Body(@JsonProperty("name") String name,
                @JsonProperty("mass") double mass,
                @JsonProperty("speed") double speed) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (!Double.isFinite(mass) || mass <= 0) {
            throw new IllegalArgumentException("Масса должна быть строго больше нуля");
        }
        if (!Double.isFinite(speed) || speed < 0) {
            throw new IllegalArgumentException("Скорость не может быть отрицательной");
        }
        this.name = name;
        this.mass = mass;
        this.speed = speed;
    }

    public String getName() { return name; }
    public double getMass() { return mass; }
    public double getSpeed() { return speed; }

    public double kineticEnergy() {
        return mass * speed * speed / 2.0;
    }

    @Override
    public String toString() {
        return String.format("Body{name='%s', mass=%.2f кг, speed=%.2f м/с}", name, mass, speed);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Body b = (Body) o;
        return Double.compare(mass, b.mass) == 0 && Double.compare(speed, b.speed) == 0
                && name.equals(b.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, mass, speed);
    }
}
