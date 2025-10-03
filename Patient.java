package Assignment2;

public class Patient {
	private String firstName;
	private String middleName;
	private String lastName;
	private String streetAddress;
	private String city;
	private String state;
	private String zipCode;
	private String emergencyName;
	private String emergencyNumber;
	/**
	 * No-Arg Constructor
	 */
	public Patient(){
	}
	/**
	 * Constructor to set all attributes for name of patient
	 * @param firstName - patients first name
	 * @param middleName - patients middle name
	 * @param lastName - patients last name
	 */
	public Patient(String firstName, String middleName, String lastName)
	{
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		
	}
	/**
	 * Constructor with all atributes
	 * @param firstName patients first name
	 * @param middleName patients middle name
	 * @param lastName patients last name
	 * @param streetAddress patients street address
	 * @param city patients city name
	 * @param state patients state name
	 * @param zipCode patients zipcode
	 * @param phoneNumber patients phone number
	 * @param emergencyName patients emergency contact name
	 * @param emergencyNumber patients emergency contact number
	 */
	public Patient(String firstName, String middleName, String lastName, String streetAddress,
			String city, String state, String zipCode,
			String emergencyName, String emergencyNumber)
	{
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.streetAddress = streetAddress;
		this.city = city;
		this.state = state;
		this.zipCode = zipCode;
		this.emergencyName = emergencyName;
		this.emergencyNumber = emergencyNumber;
	}
	//Accessors for each var
	public String getFirstName()
	{
		return firstName;
	}
	public String getMiddleName()
	{
		return middleName;
	}
	public String getLastName()
	{
		return lastName;
	}
	public String getStreetAddress()
	{
		return streetAddress;
	}
	public String getCity()
	{
		return city;
	}
	public String getState()
	{
		return state;
	}
	public String getZipCode()
	{
		return zipCode;
	}
	public String getEmergencyName()
	{
		return emergencyName;
	}
	public String getEmergencyNumber()
	{
		return emergencyNumber;
	}
	
	//mutators for each var
	public void setFirstName(String firstName)
	{
		this.firstName = firstName;
	}
	public void setMiddleName(String middleName)
	{
		this.middleName = middleName;
	}
	public void setLastName(String lastName)
	{
		this.lastName = lastName;
	}
	public void setStreetAddress(String streetAddress)
	{
		this.streetAddress = streetAddress;
	}
	public void setCity(String city)
	{
		this.city = city;
	}
	public void setState(String state)
	{
		this.state = state;
	}
	public void setZipCode(String zipCode)
	{
		this.zipCode = zipCode;
	}
	public void setEmergencyName(String emergencyName)
	{
		this.emergencyName = emergencyName;
	}
	public void setEmergencyNumber(String emergencyNumber)
	{
		this.emergencyNumber = emergencyNumber;
	}
	//Method for turning first and middle and last name into a full name
	public String buildFullName() {
		return (firstName + " " + middleName + " " + lastName);
	}
	//Method for turning street address and city and state and zip code into full address
	public String buildAddress() {
		return (streetAddress + " " + city + " " + state + " " + zipCode);
	}
	//Method for turning emergency contact's number and name into a full string
	public String buildEmergencyContact() {
		return (emergencyName + " " + emergencyNumber);
	}
	//Method to turn patient info into a full string
	public String toString() {
		return("Patient Info:\n" + 
				" Name: " + buildFullName() + "\n" +
				" Address: " + buildAddress() + "\n" +
				" Emergency Contact: " + buildEmergencyContact() + "\n");
	}
	

}
