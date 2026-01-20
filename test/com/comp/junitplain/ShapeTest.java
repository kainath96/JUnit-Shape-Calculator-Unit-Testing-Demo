package com.comp.junitplain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.comp.junitplain.ShapeCalc;

class ShapeTest {

	ShapeCalc shape = new ShapeCalc();
	@Test
	void test() {
	 	int actualValue = shape.calcSquare(5);
	 	int expectedValue = 15;
	 	assertEquals(expectedValue, actualValue, "Expected and Actual result is not matching");
	} 
	
	@Test
	void circleCalc() {
		double actual = shape.circleCalc(5);
		double expected = 78.5;
		assertEquals(expected,actual,()->"Circle value is not matching");
	}

}
