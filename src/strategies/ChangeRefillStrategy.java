package strategies;

import interfaces.RefillableStrategy;
import models.Pen;

public class ChangeRefillStrategy implements RefillableStrategy {
    @Override
    public void refill(Pen pen) {
        // ChangeRefillStrategy Implementation
        System.out.println(" ChangeRefillStrategy Implementation ...");
    }
}
