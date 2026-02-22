package com.aditya.Devopsevng1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CseRockTest {
    cseRock c=new cseRock();
	@Test
	void test() {
		int result=c.add(2, 3);
		assertEquals(5,result);
	}
	@Test
	void test1() {
		int result1=c.mul(2, 3);
		assertEquals(6,result1);
	}
}
