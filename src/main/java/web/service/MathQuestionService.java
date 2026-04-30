package web.service;

public class MathQuestionService {

	/**
	 * Calculate Q1 result - Addition.
	 */
	public static double q1Addition(String number1, String number2) {
		try {
			if (number1 == null || number2 == null || number1.trim().isEmpty() || number2.trim().isEmpty()) {
				return Double.NaN;
			}
			return Double.valueOf(number1) + Double.valueOf(number2);
		} catch (Exception e) {
			return Double.NaN;
		}
	}
	
	/**
	 * Calculate Q2 result - Subtraction.
	 */
	public static double q2Subtraction(String number1, String number2) {
		try {
			if (number1 == null || number2 == null || number1.trim().isEmpty() || number2.trim().isEmpty()) {
				return Double.NaN;
			}
			return Double.valueOf(number1) - Double.valueOf(number2);
		} catch (Exception e) {
			return Double.NaN;
		}
	}

	/**
	 * Calculate Q3 result - Multiplication.
	 */
	public static double q3Multiplication(String number1, String number2) {
		try {
			if (number1 == null || number2 == null || number1.trim().isEmpty() || number2.trim().isEmpty()) {
				return Double.NaN;
			}
			return Double.valueOf(number1) * Double.valueOf(number2);
		} catch (Exception e) {
			return Double.NaN;
		}
	}
}