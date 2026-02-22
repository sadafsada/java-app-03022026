package com.codegnan.javaapp03022026.program;
import  com.codegnan.javaapp03022026.mathematics.Division;
import java.util.Scanner;
public class MainProgram{
	public static void main(String args[]){
		Division division=new Division();
			System.out.println("the main started");

			Scanner scanner=new Scanner(System.in);
			System.out.print("enter num1 value= ");
			int num1=scanner.nextInt();

			System.out.print("enter num2 value= ");
			int num2=scanner.nextInt();

			int ans=division.divisionOfTwo(num1,num2);
			System.out.println("The Division of two number is: "+ ans);
			System.out.println("main ended");

		}
}
		
	