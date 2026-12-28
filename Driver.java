package com.kodewala.streamapi.lazyintroduction.day4;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.*;

public class Driver {
	/**
	 * @author prince
	 * this class prints the words  in a group of same length  
	 * the words that are of same length are grouped in one 
	 * and give a group number.
	 * @param args
	 */
	public static void main(String[] args) {
		
		List<String> input=Arrays.asList("kolkata","jodhpur","jaipur","kullu","manali");
		
		Map<Object,List<String>> result=input.stream().collect(Collectors.groupingBy(w->w.length()));
		
		System.out.println(result);
		
	}

}
