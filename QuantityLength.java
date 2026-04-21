public class QuantityLength {
    private double value;
    private UnitType unitType;

    public enum UnitType {
        FEET,
        INCHES
    }

    private static final double INCHES_TO_FEET = 1.0 / 12.0;

    public QuantityLength(double value, UnitType unitType) {
        this.value = value;
        this.unitType = unitType;
    }

    public double getValueInFeet() {
        if (unitType == UnitType.INCHES) {
            return value * INCHES_TO_FEET;
        }
        return value;
    }

    public boolean checkEquality(QuantityLength other) {
        return this.getValueInFeet() == other.getValueInFeet();
    }

    public static void main(String[] args) {
        QuantityLength feet1 = new QuantityLength(5.0, UnitType.FEET);
        QuantityLength feet2 = new QuantityLength(5.0, UnitType.FEET);
        System.out.println("5 feet equals 5 feet: " + feet1.checkEquality(feet2));

        QuantityLength feet3 = new QuantityLength(3.0, UnitType.FEET);
        System.out.println("5 feet equals 3 feet: " + feet1.checkEquality(feet3));

        QuantityLength inch1 = new QuantityLength(12.0, UnitType.INCHES);
        QuantityLength inch2 = new QuantityLength(12.0, UnitType.INCHES);
        System.out.println("12 inches equals 12 inches: " + inch1.checkEquality(inch2));

        QuantityLength feetAndInches = new QuantityLength(1.0, UnitType.FEET);
        QuantityLength twelveInches = new QuantityLength(12.0, UnitType.INCHES);
        System.out.println("1 foot equals 12 inches: " + feetAndInches.checkEquality(twelveInches));
    }
}