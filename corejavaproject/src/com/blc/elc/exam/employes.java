package com.blc.elc.exam;

public class employes {
	String employeeName;
	int employeeId;
	String designation;
	double salary;
	
	public employes(String employeeName,int employeeId,String designation,double salary) {
		this.employeeName=employeeName;
		this.employeeId=employeeId;
		this.designation=designation;
		this.salary=salary;
	}
	public void increaseSalary(double amount) {
		if (amount <=0) {
			System.out.println("Invalid salary amount");
		}
		else {
			this.salary=this.salary+amount;
			System.out.println("success message with updated salary");
			System.out.println(" updated salary"+this.salary);
		}
	}
	public void calculateBonus() {
		double bonus=0;
		if(this.salary >= 50000) {
			bonus=(this.salary*20.0/100);
		}
		else if(this.salary >= 30000) {
			bonus=(this.salary*15.0/100);
		}
		else if(this.salary >= 20000) {
			bonus=(this.salary*10.0/100);
		}
		else {
			bonus=(this.salary*5.0/100);
		}
		   System.out.println("Employee Name: " + employeeName);
	        System.out.println("Salary: " + salary);
	        System.out.println("Bonus: " + bonus);
	}
	public void displayDetails() {
		System.out.println("employe name="+employeeName );
		System.out.println("employe id="+employeeId );
		System.out.println("employe designation="+designation );
		System.out.println("employe salary="+salary );
	}
	
}
