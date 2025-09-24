package assign2;

public class MaternityPatient extends Patient
{
	private OurDate dueDate;
	private boolean nutritionTesting;

	private MaternityPatient()
	{
		super();
		setDueDate(new OurDate());
		setNutritionTesting(false);
	}

	private MaternityPatient(String firstName, String lastName, int healthCardNumber, OurDate birthDate, OurDate dueDate, boolean nutritionTesting)
	{
		super(firstName, lastName, healthCardNumber, birthDate);
		setDueDate(dueDate);
		setNutritionTesting(nutritionTesting);
	}

	//method to get due date
	public OurDate getDueDate() 
	{   
		return dueDate;  
	}

	//method to set due date
	private void setDueDate(OurDate dueDate)
	{
		this.dueDate = dueDate;
	}
	
	//method to get nutrition testing
	public boolean getNutritionTesting() 
	{   
		return nutritionTesting;  
	}

	//method to set nutrition testing
	private void setNutritionTesting(boolean nutritionTesting)
	{
		this.nutritionTesting = nutritionTesting;
	}
	
	//method to display maternity patient information
	public String toString() 
	{
		return super.toString() + " dueDate=" + dueDate + ", " + "nutritionTesting=" + nutritionTesting;		
	} 

	@Override
	public boolean equals(Object obj)
	{
		MaternityPatient mp = (MaternityPatient) obj;
		if(
				this.getFirstName().equals(mp.getFirstName())
			&&  this.getLastName().equals(mp.getLastName())
			&& this.getBirthDate().equals(mp.getBirthDate())
			&& this.getHealthCardNumber() == mp.getHealthCardNumber()
			&& this.getNutritionTesting() == mp.getNutritionTesting()
			&& this.getDueDate().equals(mp.getDueDate())	
				)
		{
			return true;
		}
		return false;
	}

	public int hashcode()
	{
		return this.hashCode();
	}

}