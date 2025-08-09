package com.functional;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@FunctionalInterface
interface Calculator

{
	int Calculate(int a,int b);
}
public class Operations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator add=(x,y)->{
			return x+y;
		};

		System.out.println(add.Calculate(10, 20));
		Calculator multiple=(m,n)->m*n;
		System.out.println(multiple.Calculate(2, 4));
		Calculator divide=(l,p)->l/p;
		System.out.println(divide.Calculate(800, 40));
		
		List<String> names=Arrays.asList("lilly","priya","nila","mini","mia");
		Collections.sort(names,(a,b)->a.compareTo(b));
		System.out.println(names);

	}

}
