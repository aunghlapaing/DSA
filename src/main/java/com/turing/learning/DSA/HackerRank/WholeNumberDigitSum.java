package com.turing.learning.DSA.HackerRank;

public class WholeNumberDigitSum {
	
	public int digitSum( int num )
	{
		int result = 0;
		
		String s = String.valueOf(num); // number to string
		
		int size = s.length();
		if( size > 5  )
		{
			return -1;
		}
		else
		{
			for( int i = 0; i < size; i++ )
			{
				char ch = s.charAt(i);
				result += Character.getNumericValue(ch); // char to integer
			}
			
			return result;
		}
		
	}

}
