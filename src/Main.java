import interfaces.RefillableStrategy;
import models.BallPen;
import models.GelPen;
import models.Pen;
import strategies.ChangeRefillStrategy;
import strategies.InkRefillStrategy;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        RefillableStrategy refillableStrategy = new ChangeRefillStrategy();\
        RefillableStrategy refillableStrategy = new InkRefillStrategy();
        Pen gelPen = new GelPen();
        gelPen.write();
        gelPen.refillPen(refillableStrategy);

        Pen ballPen = new BallPen();
        ballPen.write();
        ballPen.refillPen(refillableStrategy);

    }
}