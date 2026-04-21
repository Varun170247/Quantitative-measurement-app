public class Feet {
    private double value;

    public Feet(double value) {
        this.value = value;
    }

    public boolean checkEquality(Feet other) {
        return this.value == other.value;
    }

    public static void main(String[] args) {
        Feet feet1 = new Feet(5.0);
        Feet feet2 = new Feet(5.0);
        System.out.println("5 feet equals 5 feet: " + feet1.checkEquality(feet2));

        Feet feet3 = new Feet(3.0);
        System.out.println("5 feet equals 3 feet: " + feet1.checkEquality(feet3));
    }
}