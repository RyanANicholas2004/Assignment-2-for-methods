/*
 * Class: CMSC203 
 * Instructor: Professor Khandan Monshi
 * Description: This is the patient Driver to display info
 * Due: 10/2/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ryan Nicholas
*/


import java.util.Scanner;

public class PatientDriverApp {

	public static void main(String[] args) {
		//Vars for PatientInfo
		String firstName, middleName, lastName, streetAddress, city, state, emergencyName, emergencyNumber,zipCode;
		//vars for Procedure
		String procedureName, procedurePreformer, procedureDate;
		double procedureCharge;
		
		//Scanner for user input
		Scanner input = new Scanner(System.in);
		
		//patient info writer
		System.out.println("Enter Patient Info: \n");
		System.out.println("Enter First Name: ");
		firstName = input.nextLine();
		System.out.println("Enter Middle Name: ");
		middleName = input.nextLine();
		System.out.println("Enter Last Name: ");
		lastName = input.nextLine();
		System.out.println("Enter Street Address: ");
		streetAddress = input.nextLine();
		System.out.println("Enter City Name: ");
		city = input.nextLine();
		System.out.println("Enter State Name: ");
		state = input.nextLine();
		System.out.println("Enter Zip Code: ");
		zipCode = input.nextLine();
		System.out.println("Enter Emergency Contact Name: ");
		emergencyName = input.nextLine();
		System.out.println("Enter Emergency Contact Number: ");
		emergencyNumber = input.nextLine();
		
		//Building paitent object
		Patient patient = new Patient(firstName, middleName, lastName, streetAddress,city,state,zipCode,
				emergencyNumber, emergencyName);
		//Asking about Procedure 1
		System.out.println("\n Procedure 1 Information:");
		System.out.println("What is the name of the procedure?");
		procedureName = input.nextLine();
		System.out.println("What is the date of the procedure?");
		procedureDate = input.nextLine();
		System.out.println("What is the Practicioner of the procedure?");
		procedurePreformer = input.nextLine();
		System.out.println("What is the cost of the procedure?");
		procedureCharge = input.nextDouble();
		input.nextLine();
		
		//building procedure 1 object with no argument constructor
		Procedure proc1 = new Procedure();
		proc1.setProcedureName(procedureName);
		proc1.setProcedureDate(procedureDate);
		proc1.setProcedurePreformer(procedurePreformer);
		proc1.setProcedureCharge(procedureCharge);
		
		//Asking about Procedure 2
		System.out.println("\n Procedure 2 Information:");
		System.out.println("What is the name of the procedure?");
		procedureName = input.nextLine();
		System.out.println("What is the date of the procedure?");
		procedureDate = input.nextLine();
		System.out.println("What is the Practicioner of the procedure?");
		procedurePreformer = input.nextLine();
		System.out.println("What is the cost of the procedure?");
		procedureCharge = input.nextFloat();
		input.nextLine();
		
		//building procedure 2 with constructor with name and date
		Procedure proc2 = new Procedure(procedureName, procedureDate);
		proc2.setProcedurePreformer(procedurePreformer);
		proc2.setProcedureCharge(procedureCharge);
		
		//taking data for procedure 3
		System.out.println("\n Procedure 3 Information:");
		System.out.println("What is the name of the procedure?");
		procedureName = input.nextLine();
		System.out.println("What is the date of the procedure?");
		procedureDate = input.nextLine();
		System.out.println("What is the Practicioner of the procedure?");
		procedurePreformer = input.nextLine();
		System.out.println("What is the cost of the procedure?");
		procedureCharge = input.nextFloat();
		
		//Using full constructor to build procedure 3
		Procedure proc3 = new Procedure(procedureName,procedureDate,procedurePreformer,procedureCharge);
		
		//Displaying the results
		System.out.print(patient.toString());
		System.out.print("\n");		
		System.out.print(proc1.toString());
		System.out.print("\n");		
		System.out.print(proc2.toString());
		System.out.print("\n");		
		System.out.print(proc3.toString());
		System.out.print("\n");		
		
		//calculating total charge
		double total = calculateTotalCharges(proc1,proc2,proc3);
		System.out.println("Total Charges: $" + String.format("%,.2f", total));
		
		//Displaying student info
		System.out.println("\nStudent name: Ryan Nicholas");
		System.out.println("MC#: M21139689");
		System.out.println("Due Date: 10/2/2025");		

	}
	/*
	 * Method to add the charge of all procedures together and then return the total as a double.
	 */
	public static double calculateTotalCharges(Procedure p1, Procedure p2, Procedure p3)
	{
		double total = p1.getProcedureCharge() + p2.getProcedureCharge() + p3.getProcedureCharge();
		return total;
	}
	

}
