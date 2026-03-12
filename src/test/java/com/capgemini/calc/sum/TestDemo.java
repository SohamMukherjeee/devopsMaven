package com.capgemini.calc.sum;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestDemo {
 @Test
 void testSum() {	
	 Demo demo=new Demo();
	 assertEquals(60, demo.sum(30, 30));
 }
}
