/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee DwightSchrute = new Employee(1987, "Dwight", "Schrute", 4416.66);
		DwightSchrute.employeeToString();
		Employee JimHalpert = new Employee(2474, "Jim", "Halpert", 4416.66);
		JimHalpert.employeeToString();
		Employee PamBeesly = new Employee(2011, "Pam", "Beesly", 2250.0);
		PamBeesly.employeeToString();
		Employee GeraldYap = new Employee(6741, "Gerald", "Yap", 103);
		GeraldYap.employeeToString();
		
		DwightSchrute.raiseSalary(10);
		JimHalpert.raiseSalary(14);
		PamBeesly.raiseSalary(3);
		GeraldYap.raiseSalary(101);
		
		DwightSchrute.employeeToString();
		DwightSchrute.getAnnualSalary();
		JimHalpert.employeeToString();
		JimHalpert.getAnnualSalary();
		PamBeesly.employeeToString();
		PamBeesly.getAnnualSalary();
		GeraldYap.employeeToString();
		GeraldYap.getAnnualSalary();
		
		
	}
}
