public class QuantityMeasurementApp {
    private double value;

    public QuantityMeasurementApp(double value) {
        this.value = value;
    }

    public boolean checkEquality(QuantityMeasurementApp other) {
        return this.value == other.value;
    }

    public static void main(String[] args) {
        QuantityMeasurementApp feet1 = new QuantityMeasurementApp(5.0);
        QuantityMeasurementApp feet2 = new QuantityMeasurementApp(5.0);
        System.out.println("5 feet equals 5 feet: " + feet1.checkEquality(feet2));

        QuantityMeasurementApp feet3 = new QuantityMeasurementApp(3.0);
        System.out.println("5 feet equals 3 feet: " + feet1.checkEquality(feet3));
    }
}