package com.functional;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;


class Employee{
	int id;
	String name;
	String role;
    double salary;

	

    Employee(String name, String role, double salary) {
        this.name = name;
        this.role = role;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }
    
    public double getSalary() {
        return salary;
    }

    public String toString() {
        return name + " (" + role + ", " + salary + ")";
    }
}

public class StreamApi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list=Arrays.asList(1,2,3,4,5,6);
		Stream<Integer> stream=list.stream();
		stream
		.filter(i->(i%2==0))
		.forEach(System.out::println);
		
		
		List<Integer> oddNumber=list.stream()
				.filter(i->(i%2!=0))
				.toList();
		System.out.println("-------------------");

				oddNumber.forEach(System.out::println);
				System.out.println("-------------------");
			
				list
				.stream()
				.map(i->i*i)
				.forEach(System.out::println);
				System.out.println("-------------------");

				

	
		List<String> favnames=Arrays.asList("mia","lia","diya","riya","priya","shiya","shreya","vina");
		favnames
		.stream()
		.filter(name->name.startsWith("s"))
		.forEach(System.out::println);
		
		favnames
		.stream()
		.map(name->name.toUpperCase())
		.forEach(System.out::println);
		System.out.println("-------------------");
		favnames
		.stream()
		.filter(name->name.startsWith("v"))
		.map(name->name.toUpperCase())
		.forEach(System.out::println);
		
		
		List<Employee> emp=Arrays.asList(new Employee("mia","dev",9000),
				                         new Employee("ria","test",97765),
				                         new Employee("nia","analyst",277666)     );
		emp
		.stream()
		.filter(e->e.role.equals("dev"))
		.forEach(System.out::println);
		System.out.println("-------------------");
	
		emp
		.stream()
		.sorted(Comparator.comparing(Employee::getName).reversed())
		.forEach(System.out::println);
		System.out.println("-------------------");

		List<String> developers = Arrays.asList("sandeep", "naveen", "ravi", "nehru", "sarath", "raghul", "shshang");
	     List<String> testers = Arrays.asList("rajesh", "nithesh", "thirumala", "shalini", "neha", "saad", "vinay", "vaishnavi");
	     List<List<String>> emplist = Arrays.asList(developers, testers);

	     System.out.println(emplist);
	     List<String> elist=emplist
	    			.stream()
	    			.flatMap(List:: stream)
	    			.toList();
	     System.out.println(elist);
	     System.out.println("removing duplicate");
	     
	     testers.stream()
	            .distinct()
	            .forEach(System.out::println);
			System.out.println("Second Highest Salary");
			
			emp.stream()
	           .sorted(Comparator.comparing(Employee::getSalary).reversed())
	           .skip(1) 
	           .limit(1) 
	           .forEach(System.out::println);

		
	}
	 


}
