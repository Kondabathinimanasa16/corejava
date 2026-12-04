package com.blc.elc.exam;
import java.util.Scanner;
public class empelc {

	public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("enter the details.....");
         System.out.println("enter the empname.....");
         String empname=sc.nextLine();
         System.out.println("enter the empid.....");
         int empid=sc.nextInt();
          sc.nextLine();
         System.out.println("enter the empdesi.....");
         String empdesi=sc.nextLine();
         System.out.println("enter the empsalary.....");
         double empsalary=sc.nextDouble();
         
         employes obj=new employes(empname,empid,empdesi,empsalary);
         int options=0;
         do {
             System.out.println("1. Increase Salary.....");
             System.out.println("2. Calculate Bonus.....");
             System.out.println("3. View Employee Details.....");
             System.out.println("4. Exit.....");
             options=sc.nextInt();
        	 
             switch(options) {
             case 1:
            	 System.out.println("1. Increase Salary.....");
            	 double salary=sc.nextInt();
            	 obj.increaseSalary(salary);
            	 break;
             case 2:
            	 System.out.println("2. Calculate Bonus.....");
            	
            	 obj.calculateBonus();
            	 break;
             case 3:
           	  System.out.println("3. View Employee Details.....");
           	  obj.displayDetails();
           	 break;
             case 4:
            	  System.out.println("4.thankyou.....");
            	  break;
             default:
            	 System.out.println("invalid options.....");
            	 break;
             }
            	  
         }while(options!=4);
         
         
	}

}
