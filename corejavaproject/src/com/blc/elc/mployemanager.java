package com.blc.elc;

public class mployemanager {
	private String employmanagername;
	Employe obj;
  
	mployemanager(String employmanagername,Employe obj){
		this.employmanagername=employmanagername;
		this.obj=obj;
	}
	public String getemploymanagername() {
		return employmanagername;
	}
	public void promotesalary() {
	if(obj.getsalary()>20000 && (obj.getrating() >=4 && obj.getrating() <=5)) {
		double newsalary=obj.getsalary()+(obj.getsalary()*20/100);
		obj.setsalary(newsalary);
	}
	else if(obj.getsalary()>30000 && (obj.getrating() >=5 && obj.getrating() <=6)) {
		double newsalary=obj.getsalary()+(obj.getsalary()*30/100);
		obj.setsalary(newsalary);
	}
	else if(obj.getsalary()>40000 && (obj.getrating() >=6 && obj.getrating() <=7)) {
		double newsalary=obj.getsalary()+(obj.getsalary()*40/100);
		obj.setsalary(newsalary);
	}
	else if(obj.getsalary()>50000 && (obj.getrating() >=8 && obj.getrating() <=9)) {
		double newsalary=obj.getsalary()+(obj.getsalary()*50/100);
		obj.setsalary(newsalary);
	}
	else {
		System.out.println("no salary promotion");
	}
	}
}
