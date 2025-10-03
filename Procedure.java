
/*
 * Class: CMSC203 
 * Instructor: Professor Khandan Monshi
 * Description: This is the Procedure info
 * Due: 10/2/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ryan Nicholas
*/
public class Procedure {
	private String procedureName;
	private String procedureDate;
	private String procedurePreformer;
	private double procedureCharge;
	
	public Procedure()
	{
	}
	
	public Procedure(String procedureName, String procedureDate)
	{
		this.procedureName = procedureName;
		this.procedureDate = procedureDate;
	}

	public Procedure(String procedureName, String procedureDate, String procedurePreformer,
			double procedureCharge) {
		this.procedureName = procedureName;
		this.procedureDate = procedureDate;
		this.procedurePreformer = procedurePreformer;
		this.procedureCharge = procedureCharge;
	}

	//Acessors
	public String getProcedureName()
	{
		return procedureName;
	}
	public String getProcedureDate()
	{
		return procedureDate;
	}
	public String getProcedurePreformer()
	{
		return procedurePreformer;
	}
	public double getProcedureCharge()
	{
		return procedureCharge;
	}
	//Mutators
	public void setProcedureName(String procedureName)
	{
		this.procedureName = procedureName;
	}
	public void setProcedureDate(String procedureDate)
	{
		this.procedureDate = procedureDate;
	}
	public void setProcedurePreformer(String procedurePreformer)
	{
		this.procedurePreformer = procedurePreformer;
	}
	public void setProcedureCharge(double procedureCharge)
	{
		this.procedureCharge = procedureCharge;
	}
	
	public String toString()
	{
		return("\tProcedure: " + procedureName + "\n" + 
				"\tProcedureDate: " + procedureDate + "\n" +
				"\tPractitioner: " + procedurePreformer + "\n" +
				"\tCharge=" + procedureCharge + "\n");
	}
	
	

}
