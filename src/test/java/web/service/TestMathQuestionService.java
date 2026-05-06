package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

	@Test
	public void testQ1AdditionValidNumbers() {
		Assert.assertEquals(3.0, MathQuestionService.q1Addition("1", "2"), 0.001);
	}

	@Test
	public void testQ1AdditionEmptyNumber1() {
		Assert.assertEquals(0.0, MathQuestionService.q1Addition("", "2"), 0.001);
	}

	@Test
	public void testQ1AdditionInvalidInput() {
		Assert.assertEquals(0.0, MathQuestionService.q1Addition("abc", "2"), 0.001);
	}

	@Test
	public void testQ2SubtractionValidNumbers() {
		Assert.assertEquals(6.0, MathQuestionService.q2Subtraction("10", "4"), 0.001);
	}

	@Test
	public void testQ2SubtractionEmptyNumber2() {
		Assert.assertEquals(0.0, MathQuestionService.q2Subtraction("10", ""), 0.001);
	}

	@Test
	public void testQ2SubtractionInvalidInput() {
		Assert.assertEquals(0.0, MathQuestionService.q2Subtraction("ten", "4"), 0.001);
	}

	@Test
	public void testQ3MultiplicationValidNumbers() {
		Assert.assertEquals(20.0, MathQuestionService.q3Multiplication("4", "5"), 0.001);
	}

	@Test
	public void testQ3MultiplicationEmptyInput() {
		Assert.assertEquals(0.0, MathQuestionService.q3Multiplication("", "5"), 0.001);
	}

	@Test
	public void testQ3MultiplicationInvalidInput() {
		Assert.assertEquals(0.0, MathQuestionService.q3Multiplication("hello", "5"), 0.001);
	}
}