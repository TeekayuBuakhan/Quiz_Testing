import org.junit.Test;
import static org.junit.Assert.*;

public class BMItest {
    
    @Test
    public void testCalculateBMI() {
        BMI bmiCalculator = new BMI();

        // Test case 1: Underweight
        String result1 = bmiCalculator.calculateBMI(50, 1.75);
        assertEquals("BMI: 16.33, Category: Underweight", result1);

        // Test case 2: Normal
        String result2 = bmiCalculator.calculateBMI(70, 1.75);
        assertEquals("BMI: 22.86, Category: Normal", result2);

        // Test case 3: Overweight
        String result3 = bmiCalculator.calculateBMI(85, 1.75);
        assertEquals("BMI: 27.76, Category: Overweight", result3);

        // Test case 4: Obese
        String result4 = bmiCalculator.calculateBMI(100, 1.75);
        assertEquals("BMI: 32.65, Category: OBESE", result4);
    }
}