import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Initialize scanner to take user input

        // Take user input for weight in kilograms
        System.out.println("Enter your weight in kilograms (kg): ");
        double weight = scanner.nextDouble(); 

        // Take user input for height in meters
        System.out.println("Enter your height in meters (m): ");
        double height = scanner.nextDouble(); 

        // Calculate BMI using the formula: BMI = weight / (height * height)
        double bmi = weight / (height * height);

        // Display the calculated BMI
        System.out.printf("Your BMI is: %.2f\n", bmi);

        // Determine the BMI category based on the value
        if (bmi < 18.5) {
            System.out.println("You are underweight.");
        } else if (bmi >= 18.5 && bmi < 24.9) {
            System.out.println("You have a normal weight.");
        } else if (bmi >= 25 && bmi < 29.9) {
            System.out.println("You are overweight.");
        } else {
            System.out.println("You are obese.");
        }

        scanner.close(); // Close the scanner
    }
} 
