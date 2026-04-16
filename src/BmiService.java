public class BmiService {
    public int Calculate(double height, double weight) {
        double bmi = weight / Math.pow(height, 2);

        return (int) bmi;
    }
}