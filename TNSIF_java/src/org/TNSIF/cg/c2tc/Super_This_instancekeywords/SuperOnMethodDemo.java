package org.TNSIF.cg.c2tc.Super_This_instancekeywords;

class Patient1 {
	String PatientId ="p201";
	String name ="Nagesh";
	void showBill() {
		System.out.println("Patient ID: "+PatientId);
		System.out.println("Nmae :" +name);
	}
}
class InsurePatient1 extends Patient1 {
	String insuranceCompany="Star Health";
	void showBill() {
		super.showBill();
		System.out.println("Insurance :" +insuranceCompany);	
	}
}
public class SuperOnMethodDemo {
	 public static void main(String[]args) {
		 InsurePatient1 inpatient=new InsurePatient1();
		inpatient.showBill();
	 }

}
