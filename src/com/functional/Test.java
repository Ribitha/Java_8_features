package com.functional;
@FunctionalInterface
interface Demo

{
	void disp();
}

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo d1=new Demo() {
		public void disp() {
			System.out.print("hello world!");
		}
	};
	
	d1.disp();
	Demo d2=()->{
		System.out.print("wellcome guys!");
	};
	
  }
}




