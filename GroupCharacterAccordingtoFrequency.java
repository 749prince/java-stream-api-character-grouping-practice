package com.kodewala.streamapi.lazyintroduction.day4;
import java.util.*;
import java.util.Map.Entry;
import java.util.stream.Collectors;
public class GroupCharacterAccordingtoFrequency {

	/**
	 * @author prince
	 * this class will group character according to there frequency 
	 * in a particular string.the logic is shown below
	 * @param args
	 */
	
	public static void main(String[] args) {
		
		String str = "aabbccc";
		
		Map<Object,Long> result=str.chars().mapToObj(e->(char)e).collect(Collectors.groupingBy(e->e,Collectors.counting()));
		//System.out.println(result);
		
		Map<Object, List<Object>> mapp= result.entrySet().stream().
				collect(Collectors.groupingBy(e->e.getValue(),Collectors.
						mapping(e->e.getKey(), Collectors.toList()
								)
						));
		
		System.out.println(mapp);
	}
	
}
