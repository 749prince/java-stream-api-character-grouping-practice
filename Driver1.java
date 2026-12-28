package com.kodewala.streamapi.lazyintroduction.day4;
import java.util.*;
import java.util.concurrent.ForkJoinPool.ManagedBlocker;
public class Driver1 {

	
	public static void main(String[] args) {
		
		//call char in indivisual stream 
		String str="Apple";
		//chars   will convert to  teh string to charaterinteger that is aski value and after that maptoobj will
		//convert it  to object of map  then we can perform any operstion on it.
		str.chars().mapToObj(c-> (char) c).forEach(w->System.out.println(w));
		
	}
}
