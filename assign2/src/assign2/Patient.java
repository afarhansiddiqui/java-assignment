package assign2;

public class Patient 
{

	//declaration of variables
		private String firstName;
		private String lastName;
		private int healthCardNumber;
		OurDate birthDate;

		//default constructor
		public Patient() 
		{
			this.firstName = "null";
			this.lastName = "null";
			this.healthCardNumber = 0;
			this.birthDate = new OurDate();
		}

		//constructor with parameters
		public Patient(String firstName, String lastName, int healthCardNumber, OurDate birthDate) 
		{
			setFirstName(firstName);
			setLastName(lastName);
			setHealthCardNumber(healthCardNumber);
			setBirthDate(birthDate);
		} 
		
		//method to get first name
		public String getFirstName() 
		{   
			return firstName;  
		}
		
		//method to set first name
		private void setFirstName(String firstName)
		{
			this.firstName = firstName;
		}
		
		//method to get last name
		public String getLastName()
		{
			return lastName;
		}
		
		//method to set last name
		private void setLastName(String lastName)
		{
			this.lastName = lastName;
		}
		
		//method to get health card number
		public int getHealthCardNumber()
		{
			return healthCardNumber;
		}
		
		//method to set health card number
		private void setHealthCardNumber(int healthCardNumber)
		{
			this.healthCardNumber = healthCardNumber;
		}
		
		//method to get birth date
		public OurDate getBirthDate()
		{
			return birthDate;
		}
		
		//method to set birth date
		private void setBirthDate(OurDate birthDate)
		{
			this.birthDate = birthDate;
		}
		
		//method to display patient information
		public String toString() 
		{
			return "firstName=" + firstName + ", " + "lastName=" + lastName + ", " 
		+ "birthDate=" + "day=" + birthDate.getDay() + ", " + "month=" + birthDate.getMonth() + ", " 
					+ "year=" + birthDate.getYear() + ", " + "healthCardNumber=" + healthCardNumber;		
		} 
		
		@Override
		public boolean equals(Object obj)
		{
			Patient p = (Patient) obj;
			if (
//				this.getFirstName().equals(p.getFirstName())
//			&&  this.getLastName().equals(p.getLastName())
//			&& this.getBirthDate().equals(p.getBirthDate())
//			&& 
			this.getHealthCardNumber() == p.getHealthCardNumber()
			   )
			{
				return true;
			}
			return false;
		}
		
		public int hashCode()
		{
			return this.hashCode();
		}
}
