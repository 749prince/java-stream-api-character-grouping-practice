package com.kodewala.streamapi.lazyintroduction.day4;
import java.util.*;

/**
 * This is the class that prints  each words of the
 * string. 
 */
public class PrintEachCharacterOfAString {
	
	public static void main(String[] args) {
		
		String str = "KODEWALA";
		
		//this is the logic  behind the printing
		str.chars().mapToObj(e->(char) e).forEach(e->System.out.println(e));
		
	}

}
