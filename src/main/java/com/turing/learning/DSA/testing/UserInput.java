package com.turing.learning.DSA.testing;

import java.util.Scanner;

public class UserInput {
	
	static void printFunct(String firstName, String lastName, int age)
	{
		System.out.println( "Print function start here!" );
		
		System.out.println( "First Name: " +firstName);
		System.out.println( "Last Name: " +lastName );
		System.out.println( "Age: "+ age);
	}
	
	public static void main( String[] args )
	{
		Scanner sc = new Scanner( System.in );
		
		System.out.print( "Enter an age: " );
		int age = sc.nextInt();
		
		sc.nextLine(); // to handle fall through
		
		System.out.print( "Enter a First Name: " );
		String firstName = sc.nextLine(); // will listen input after \n and get input after \n
		
		System.out.print( "Enter a Last Name: " );
		String lastName = sc.nextLine();
		
		printFunct(firstName, lastName, age);
	
		sc.close();
		
	}

}
