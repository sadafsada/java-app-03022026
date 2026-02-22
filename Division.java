package com.codegnan.javaapp03022026.mathematics;

public class Division{
	public int divisionOfTwo(int number1,int number2){
		System.out.println("divide started");
		System.out.println("1st value "+number1);
		System.out.println("2nd value "+number2);
		int result=0;
		try{
			result=number1/number2;
		}
		catch(ArithmeticException arithmeticException){
					
		}
		System.out.println("1st value/2nd value "+ result);
		System.out.println("divide ended");
		return result;
	}

}
		