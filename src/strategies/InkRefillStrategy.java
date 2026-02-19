package strategies;

import interfaces.RefillableStrategy;
import models.Pen;

public class InkRefillStrategy implements RefillableStrategy {
    @Override
    public void refill(Pen pen) {
        // InkRefillStrategy Implementation
        System.out.println(" InkRefillStrategy Implementation ...");
    }
}
