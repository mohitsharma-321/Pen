package models;

import interfaces.RefillableStrategy;
import interfaces.Writtable;

public abstract class Pen implements Writtable {

    String name;
    String brand;
    Double cost;
    Pentype pentype;
    RefillableStrategy refillableStrategy;

    public void refillPen(RefillableStrategy strategy) {
        this.refillableStrategy = strategy;
        this.refillableStrategy.refill(this);
    }
}
