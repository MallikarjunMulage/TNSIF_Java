package org.TNSIF.cg.c2tc.oops;

class Bank {
	void getLoanIntrest() {
		System.out.println("general intrest rate");
	}
	class SBI extends Bank {
		void getLoanIntrest() {
			System.out.println("general intrest rate :7%");
		}
	}
	class HDFC extends Bank {
		void getLoanIntrest() {
			System.out.println("general intrest rate :7.6%");
		}
		}
}
    public class MethodOverridingDemo {
    	 public static void main(String[]args) {
    		 Bank obj =new Bank ();
    		 obj.getLoanIntrest();
    		 obj.getLoanIntrest();
    	 }
    }
