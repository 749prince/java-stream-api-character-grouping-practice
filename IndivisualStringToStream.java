package com.kodewala.streamapi.lazyintroduction.day4;
import java.util.*;
import java.util.stream.Collectors;
public class IndivisualStringToStream {
	
	/**
	 * this is the practice of the stream of integersand maptoobject methods in the streamapi.
	 * @param args
	 */
	public static void main(String[] args) {
		
		String str="kingofthejungle";
		
		Map<Object,Long> result=str.chars().mapToObj(e->(char) e).collect(Collectors.groupingBy(c->c,Collectors.counting()));
		
		
	}
	
}
