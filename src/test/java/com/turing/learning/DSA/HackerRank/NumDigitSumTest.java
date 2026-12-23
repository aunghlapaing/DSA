package com.turing.learning.DSA.HackerRank;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class NumDigitSumTest {
	
	/*
	 * A A A
	 * Arrange
	 * Act
	 * Assert
	 * 
	 * */
	WholeNumberDigitSum sum = new WholeNumberDigitSum(); // got a place at heap memory
	
	@Test
	void twoDigitTest()
	{	
		int num = 12;
		int result = sum.digitSum(num);
		
		assertEquals( 3, result );
		
	}
	
	@Test
	void FiveDigitTest()
	{
		int num = 12345;
		assertEquals( 15, sum.digitSum(num) );
	}
	
	@Test
	void edgeCase()
	{
		int num = 100000;
		
		assertEquals( -1, sum.digitSum(num) );
		
		
	}

}
