package com.Junit;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.Test;
import org.junit.BeforeClass;

public class CalcTest {
	Calculator calci = new Calculator();
	@BeforeClass
	public static void beforeAll() {
		System.out.println("BeforeAll Started");
	}
	@Before
	public void before() {
		System.out.println("Testing of API starts");
	}

	@After
	public void after() {
		System.out.println("Testing of API done");
	}
	@AfterClass
	public static void afterAll() {
		System.out.println("AfterAll Ended");
	}

	@Test
	public void testadd() {
		System.out.println(calci.addition(0, 0));
	}

	@Test
	public void testsub() {
		System.out.println(calci.subtraction(10, 20));
	}

	@Test
	public void testmul() {
		System.out.println(calci.multiplication(10, 20));
	}

	@Test
	public void testdiv() {
		System.out.println(calci.division(10, 20));
	}

	@Test
	public void testStrig() {
		System.out.println(calci.name("Mukesh"));
	}

}
