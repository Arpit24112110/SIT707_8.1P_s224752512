package web.service;

/**
 * Math functions for STEM questions.
 */
public class MathQuestionService {

	/**
	 * Q1 Addition
	 */
	public static double q1Addition(String number1, String number2) {

		if (number1 == null || number2 == null ||
			number1.isEmpty() || number2.isEmpty()) {
			return 0;
		}

		try {
			double result = Double.valueOf(number1) + Double.valueOf(number2);
			return result;
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	/**
	 * Q2 Subtraction
	 */
	public static double q2Subtraction(String number1, String number2) {

		if (number1 == null || number2 == null ||
			number1.isEmpty() || number2.isEmpty()) {
			return 0;
		}

		try {
			double result = Double.valueOf(number1) - Double.valueOf(number2);
			return result;
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	/**
	 * Q3 Multiplication
	 */
	public static double q3Multiplication(String number1, String number2) {

		if (number1 == null || number2 == null ||
			number1.isEmpty() || number2.isEmpty()) {
			return 0;
		}

		try {
			double result = Double.valueOf(number1) * Double.valueOf(number2);
			return result;
		} catch (NumberFormatException e) {
			return 0;
		}
	}
}