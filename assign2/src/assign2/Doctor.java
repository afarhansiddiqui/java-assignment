package assign2;

public class Doctor 
{
	//declaration of variables
			private String firstName;
			private String lastName;
			private String specialty; 

			//default constructor
			public Doctor() 
			{
				this.firstName = null;
				this.lastName = null;
				this.specialty = null;
			}

			//constructor with parameters
			public Doctor(String firstName, String lastName, String specialty) 
			{
				setFirstName(firstName);
				setLastName(lastName);
				setSpecialty(specialty);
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
			
			//method to get specialty
			public String getSpecialty()
			{
				return specialty;
			}
			
			//method to set specialty
			private void setSpecialty(String specialty)
			{
				this.specialty = specialty;
			}

			//method to display name and specialty
			public String toString() 
			{
				return " " + firstName + " " + lastName + " " + specialty;
			}

			@Override
			public boolean equals(Object obj)
			{
				Doctor d = (Doctor) obj;
				if(
					this.getFirstName().equals(d.getFirstName())
				&& this.getLastName().equals(d.getLastName())
				&& this.getSpecialty().equals(d.getSpecialty())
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
