public class BMI {
    
    public String calculateBMI(double weight, double height) {
        double bmi = weight / (height * height);
        String category;

        if (bmi < 18.5) {
            category = "Underweight";
        } else if (bmi < 24.9) {
            category = "Normal";
        } else if (bmi < 29.9) {
            category = "Overweight";
        } else {
            category = "OBESE";
        }

        return String.format("BMI: %.2f, Category: %s", bmi, category);
    }
}