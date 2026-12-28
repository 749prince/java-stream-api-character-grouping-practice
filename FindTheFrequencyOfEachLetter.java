package com.kodewala.streamapi.lazyintroduction.day4;
import java.util.*;
import java.util.stream.Collectors;
public class FindTheFrequencyOfEachLetter {
	
	public static void main(String[] args) {
		
		
		String str="Apple";
		
		Map<Object,Long> result=str.chars().mapToObj(c-> (char) c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
		
		//First it will convert the str into the stream of integers that is askicodes and then it will convert that to objecto of character and 
		//then it wilol collect it by grouping the character and the counting of that  character in that paticular string.
		//the main key words are chars   and then maptoobj  and then collect  and then collectors and then counting. 
		
		/**
		 * we need to remember the key words and also the flow of the program that is happening insid ethe code means
		 * the converting of string to teh straem of integers and then to   object of charcter and then collect it  by the
		 * group of taht  object and number of time it occurs in that string ..  
		 * in this way  we can so many thing  that   like when we want  to make specific changes to a particulae word or place han
		 * after that we will be able to  hold the indivisual places in the string that cna be added.
		 * 
		 * 
		 */
		
	}

}
