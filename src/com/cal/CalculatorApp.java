package com.cal;

public class CalculatorApp {

	public static void main(String[] args) {
		double number1 = 109;
		int number2 = 6;
		double result;
		result = calculateSum(number1, number2);
		System.out.println(result);
		result = calculateSubtract(number1, number2);
		System.out.println(result);
		result = calculateMultiply(number1, number2);
		System.out.println(result);
		result = calculateDivison(number1, number2);
		System.out.println(result);

	}// end of main method

	public static double calculateSum(double number1, int number2) {
		double result = number1 + number2;
		return result;

	}

	public static double calculateSubtract(double number1, int number2) {
		double result = number1 - number2;
		return result;

	}

	public static double calculateMultiply(double number1, int number2) {
		double result = number1 * number2;
		return result;

	}

	public static double calculateDivison(double number1, int number2) {
		double result = number1 / number2;
		return result;

	}
}
