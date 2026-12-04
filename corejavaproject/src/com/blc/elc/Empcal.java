package com.blc.elc;

public class Empcal {

	public static void main(String[] args) {
		Employe obj=new Employe("manu",101,30000.0,3);
		
		System.out.println("promotion...........................");
		mployemanager obj2=new mployemanager("manasa",obj);
		obj2.promotesalary();
		obj.printdetails();
	}

}
