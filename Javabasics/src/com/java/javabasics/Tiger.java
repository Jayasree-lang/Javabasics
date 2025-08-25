/**
 * 
 */
package com.java.javabasics;
// tiger is new class-child
// animalis a parent class
//extends is a java keyword
//inheritence 
public class Tiger extends Animal{
	public static void main(String a[])
	{
		//Tiger t=new animal(); left hand side of=takes the value of rhs
		Animal a1=new Tiger();
		a1.drinkwater();//child which is tiger will drink water
		a1.eat();//child which is tiger will eat
		a1.foodHabit();//this is a behaviour of food habit
	}
}

