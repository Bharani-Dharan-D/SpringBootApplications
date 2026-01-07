package com.Junit;

import static org.junit.Assert.assertEquals;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class AssertTest {
	static Calculator calci = new Calculator();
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
	public  void testadd() {
		assertEquals(calci.addition(0, 0),0);
	}


}
