package com.kodewala.streamapi.lazyintroduction.day4;
import java.util.*;
import java.util.stream.Collectors;


/**
 * this  will group the cities according to there 
 * length and also print it.
 */
public class GroupCitiesAccordingtoNameLength {

	
	
	      public static void main(String[] args) {
			
	    	  List<String> cities = Arrays.asList(
	    			    "Delhi", "Kolkata", "Mumbai",
	    			    "Pune", "Jaipur", "Goa"
	    			);
	    	  
	    	 Map<Object, List<String>> result=cities.stream().collect(Collectors.groupingBy(e->e.length()));
	    			 
	    			System.out.println(result);
		}
	
}
