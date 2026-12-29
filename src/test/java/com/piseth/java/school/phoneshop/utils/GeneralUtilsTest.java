package com.piseth.java.school.phoneshop.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class GeneralUtilsTest {
	@Test
	public void testToIntegrList() {
		// Given 
		List<String> names = List.of("Dara","Cheata","Thida"); 
		//When 
		List<Integer> list = GeneralUtils.toIntegrList(names);
		// Then // Expect Result [4,6,5]
		assertEquals(3, list.size()); //mean expect list size = 3;
		assertEquals(4, list.get(0)); // mean expect list[0] = 4;
		assertEquals(6, list.get(1)); // mean expect list[1] = 6;
		assertEquals(5, list.get(2)); // mean expect list[2] = 5; 
	}
	
	@Test
	public void testGetEvenNumber() {
		List<Integer> nums = List.of(1,2,3,4,5,6,7,8,9);
		List<Integer> listEvenNum = GeneralUtils.getEvenNumber(nums);
		assertEquals(4, listEvenNum.size());
		assertEquals(2, listEvenNum.get(0));
		assertEquals(4, listEvenNum.get(1));
		assertEquals(6, listEvenNum.get(2));
		assertEquals(8, listEvenNum.get(3));
	}
}
