public class Inches {
    private double value;

    public Inches(double value) {
        this.value = value;
    }

    public boolean checkEquality(Inches other) {
        return this.value == other.value;
    }

    public static void main(String[] args) {
        Inches inch1 = new Inches(12.0);
        Inches inch2 = new Inches(12.0);
        System.out.println("12 inches equals 12 inches: " + inch1.checkEquality(inch2));

        Inches inch3 = new Inches(6.0);
        System.out.println("12 inches equals 6 inches: " + inch1.checkEquality(inch3));
    }
}