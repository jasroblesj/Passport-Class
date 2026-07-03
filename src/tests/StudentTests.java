package tests;

import static org.junit.Assert.*;

import org.junit.Test;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;

import programs.Passport;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)

public class StudentTests {
	/*
	 * Each method in a JUnit StudentTest class represents a test. You can write
	 * code in a method of this class as you do in the main method of a driver. 
	 * As you write your code, define methods in this class that test each of 
	 * the methods you need to implement. When you run a method you can have 
	 * System.out.println statements to see the results of your code. Using 
	 * this approach is simpler than defining driver classes.
	 * 
	 * For this project you don't need to worry about adding assertions (we will
	 * talk about them soon). If you don't add assertions, by default, every test
	 * will pass (so when you run your student tests you will see a green bar).  
	 * We have left two examples of tests below so you can see how you can test
	 * your code.
	 * 
	 * You can run a single test (e.g., testingtoString() below) by double-clicking
	 * on the method's name and selecting Run-->Run As-->JUnit Test.  You can also
	 * double-click on the method's name and select the white triangle that is inside
	 * of a green circle (under Navigate menu entry).
	 */
	
	@Test
	public void testingtoString() {
		Passport passport1 = new Passport("Rose", "Sanders");
		System.out.println(passport1);
	}

	@Test
	public void testingSetSeparator() {
		//can i edit to have get too?
		Passport passport1 = new Passport("Tom", "Johnson");
		System.out.println(passport1);
		
		passport1.setSeparator('#');
		System.out.println(passport1);
	}
	
	@Test
	public void testingCustom() {
		Passport passport1 = new Passport("Makenzie", "Rae", "Kadjeski");
		System.out.print(passport1);
	}
	
	@Test
	public void testingCustom2() {
		Passport passport1 = new Passport("Jasmin", "Robles");
		System.out.print(passport1);
	}
	
	@Test
	public void testingPassportObject() {
		Passport passport1 = new Passport("Jasmin", "Robles");
		System.out.println(passport1);
		Passport passport2 = new Passport();
		System.out.println(passport2);
	}
	
	@Test
	public void testingAddAndGetStamp() {
		Passport passport1 = new Passport();
		System.out.println(passport1);
		
		passport1.addStamp("Italy");
		System.out.print(passport1.getStamps());
	}
	
	@Test
	public void testingGetSeparator() {
		Passport passport1 = new Passport();
		System.out.println(passport1);
		
		System.out.print(passport1.getSeparator());
	}
	
	@Test
	public void testingEquals() {
		Passport passport1 = new Passport();
		System.out.println(passport1);
		
		Passport passport2 = new Passport();
		System.out.println(passport2);
		
		Passport passport3 = new Passport();
		System.out.println(passport3);
		
		System.out.println(passport1.equals(passport2));
		System.out.println(passport1.equals(passport3));
		System.out.println(passport2.equals(passport3));
		
	}
	
	@Test
	public void testingCompareTo() {
		Passport passport1 = new Passport("Natalia", "Miros", "Juarez");
		System.out.println(passport1);
		
		Passport passport2 = new Passport("Elizabeth", "Sarah", "Robles");
		System.out.println(passport2);
		
		Passport passport3 = new Passport("Jasmin", "Janette", "Robles");
		System.out.println(passport3);
		
		Passport passport4 = new Passport("Jasmin", "Janette", "Robles");
		System.out.println(passport4);
		
		Passport passport5 = new Passport("Jasmin", "", "Robles");
		System.out.println(passport5);
		
		System.out.println(passport1.compareTo(passport2) < 0);
		System.out.println(passport1.compareTo(passport3) > 0);
		System.out.println(passport4.compareTo(passport3) == 0);
		System.out.println(passport5.compareTo(passport3) < 0);
		
	}
	
	@Test
	public void testingGetNumberOfPassportObjects() {
		Passport passport1 = new Passport();
		System.out.println(passport1);
		
		System.out.print(Passport.getNumberOfPassportObjects());
	}
	
	@Test
	public void testingResetNumberOfPassportObjects() {
		Passport passport1 = new Passport("Natalia", "Miros", "Juarez");
		System.out.println(passport1);
		
		Passport passport2 = new Passport("Elizabeth", "Sarah", "Robles");
		System.out.println(passport2);
		
		Passport passport3 = new Passport("Jasmin", "Janette", "Robles");
		System.out.println(passport3);
		
		System.out.println(Passport.getNumberOfPassportObjects());
		Passport.resetNumberOfPassportObjects();
		
		System.out.println(Passport.getNumberOfPassportObjects());


	}
	
	@Test
	public void testingNormalize() {
		Passport passport1 = new Passport("Natalia", "Miros", "Juarez");
		System.out.println(passport1);
		
		System.out.println(Passport.normalize(passport1, true));
		System.out.println(Passport.normalize(passport1, false));

	}
	
	@Test
	public void testingChangeLastName() {
		Passport passport1 = new Passport("Natalia", "Miros", "Juarez");
		System.out.println(passport1);
		
		System.out.println("Changed: " + passport1.changeLastname("Robles"));
		System.out.println("New name: " + passport1);

	}
	
//	@Test
//	public void testingValidateAndFormat() {
//		System.out.println(Passport.validateAndFormat("JasMin RoblEs"));
//		System.out.println(Passport.validateAndFormat("Jasmin Robles"));
//		System.out.println(Passport.validateAndFormat(""));
//
//	}
	
	
	
	
	
}