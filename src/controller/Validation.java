package controller;

import java.util.Scanner;

public class Validation {

    private static final Scanner sc = new Scanner(System.in);

    public double checkPositionDouble(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = sc.nextLine().trim();

            try {
                double number = Double.parseDouble(input);
                if (number > 0) {
                    return number;
                }
                System.err.println("NOT is position double, input again: ");
            } catch (Exception e) {
                System.err.println("NOT is Number, input again: ");
            }
        }
    }

    public double[] inputSideOfTriangle() {
        while (true) {
            double a = checkPositionDouble("Input Side A: ");
            double b = checkPositionDouble("Input Side B: ");
            double c = checkPositionDouble("Input Side C: ");

            if (a + b > c && a + c > b && b + c > a) {
                return new double[]{a, b, c};
            } else {
                System.err.println("3 Side Invalid, input again: ");
            }
        }
    }

}//end class

