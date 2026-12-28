package com.kodewala.streamapi.lazyintroduction.day4;
import java.util.*;
import java.util.stream.Collectors;
public class FrequencyOfEachCharacter {

	public static void main(String[] args) {
		//this class will count how many time 
		//a letter has occured in a string.
		String str = "banana";
		Map<Object,Long> result=str.chars().mapToObj(e->(char) e).collect(Collectors.groupingBy(w->w,Collectors.counting()));
		System.out.println(result);
	}
}