package assign2;

public class OutPatient extends Patient
{
	private double distanceFromClinic;
	private boolean mobility;

	private OutPatient()
	{
		super();
		setDistanceFromClinic(0.0d);
		setMobility(false);
	}

	private OutPatient(String firstName, String lastName, int healthCardNumber, OurDate birthDate, double distanceFromClinic, boolean mobility)
	{
		super(firstName, lastName, healthCardNumber, birthDate); 
		setDistanceFromClinic(distanceFromClinic);
		setMobility(mobility);
	}
	
	public double getDistanceFromClinic()
	{
		return this.distanceFromClinic;
	}
	
	private void setDistanceFromClinic(double distanceFromClinic)
	{
		this.distanceFromClinic = distanceFromClinic;
	}
	
	public boolean getMobility()
	{
		return this.mobility;
	}
	
	private void setMobility(boolean mobility)
	{
		this.mobility = mobility;
	}

	//method to display out patient information
	public String toString() 
	{
		return super.toString() + " distanceFromClinic=" + distanceFromClinic + ", " + "mobility=" + mobility;		
	} 

	@Override
	public boolean equals(Object obj)
	{
		OutPatient op = (OutPatient) obj;
		if(
				this.getFirstName().equals(op.getFirstName())
			&&  this.getLastName().equals(op.getLastName())
			&& this.getBirthDate().equals(op.getBirthDate())
			&& this.getHealthCardNumber() == op.getHealthCardNumber()
		&& this.distanceFromClinic == op.distanceFromClinic
		&& this.mobility == op.mobility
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
