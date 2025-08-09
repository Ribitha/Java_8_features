package com.functional;
@FunctionalInterface
interface PaymentService{
void MakePayment();
}
class DebitCard{
	void MakePaymentUsingDebit() {
		System.out.println("making payment using debit card");
	}
}

public class MethodReference {

	public static void main(String[] args) {
		DebitCard dc=new DebitCard();
		PaymentService ps1=()->
		                     System.out.println("making payment using crrdit card");
		PaymentService ps=dc::MakePaymentUsingDebit;
		ps.MakePayment();
		ps1.MakePayment();

	}

}

