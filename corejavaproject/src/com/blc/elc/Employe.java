package com.blc.elc;

public class Employe {
private String empName;
private int empId;
private double salary;
private int rating;

public Employe( String empName, int empId,double salary,int rating) {
	this.empName=empName;
	this.empId=empId;
	this.salary=salary;
	this.rating=rating;
}
public void setempName(String empName) {
	this.empName=empName;
}
public void setempId(int empId) {
	this.empId=empId;
}
public void setsalary(double salary) {
	this.salary=salary;
}
public void setrating(int rating) {
	this.rating=rating;
}
public String getempName() {
	return empName;
}
public int getempId() {
	return empId;
}
public double getsalary() {
	return salary;
}
public int getrating() {
	return rating;
}

public void printdetails() {
	System.out.println("emp name="+  this.empName);
	System.out.println("emp id="+  this.empId);
	System.out.println("emp salary="+  this.salary);
	System.out.println("emp rating="+   this.rating);
}
}
