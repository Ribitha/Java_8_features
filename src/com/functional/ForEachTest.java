package com.functional;

import java.util.Arrays;
import java.util.List;

public class ForEachTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> movies=
				   Arrays.asList("krbera","bahubali","kingdom","business man","tourism");
		movies.forEach(System.out::println);
		movies.forEach(movie->System.out.println(movie));
				   		

	}

}
