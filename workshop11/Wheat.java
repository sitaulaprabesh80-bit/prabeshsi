package workshop11;


/**
 * Write a description of class Wheat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Wheat extends Crop implements Transportable {
    public Wheat(double landArea) {
        super("Wheat", "Winter", landArea);
    }
    @Override
    public double calculateYield() {
        return landArea * 3.2;
    }
    @Override
    public double calculateWaterRequirement() {
        return landArea * 555;
    }
    @Override
    public double calculateTransportCost() {
        return landArea * 1234;
    }
    @Override
    public String getTransportMethod() {
        return "Mini Truck";
    }
}
