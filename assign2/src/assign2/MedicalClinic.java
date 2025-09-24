package assign2;

import java.util.ArrayList;

public class MedicalClinic
{
	//declaration of variables
	private ArrayList<Appointment> appointments = new ArrayList<Appointment>();
	private ArrayList<Patient> patients = new ArrayList<Patient>();
	private ArrayList<Doctor> doctors = new ArrayList<Doctor>();
	private static int numberAppointments = 0;
	private static int numberPatients = 0;
	private static int numberDoctors = 0;
	private static final int MAXAPPOINTMENTS = 5;
	private static final int MAXPATIENTS = 5;
	private static final int MAXDOCTORS = 5;

	public MedicalClinic()
	{
		this.appointments = new ArrayList<Appointment>();
		this.patients = new ArrayList<Patient>();
		this.doctors = new ArrayList<Doctor>();
		doctors.add(new Doctor("Singh","Vikash","endocrinologist"));
		doctors.add(new Doctor("Miller","Susan","cardiologist"));
		doctors.add(new Doctor("Do","Tanh","neurologist"));
		doctors.add(new Doctor("DaSilva","Francois","internist"));
		doctors.add(new Doctor("Chin","Judy","Family Physician"));
	}

	public void addPatient(String lastName, String firstName, int healthCardNumber, OurDate date, int patientType)
	{
		this.patients.add(new Patient(firstName, lastName, healthCardNumber, date));
	}

	public void addAppointment(Patient patient, Doctor doctor, OurDate date)
	{
		this.appointments.add(new Appointment(patient, doctor, date));
	}

	public void cancelAppointment(int index)
	{
		this.appointments.remove(index);
	}

	public int getNumberAppointments()
	{
		return this.numberAppointments;
	}

	public int getNumberPatients()
	{
		return this.numberPatients;
	}

	public int getNumberDoctors()
	{
		return this.numberDoctors;
	}

	public int getMaxAppointments()
	{
		return this.MAXAPPOINTMENTS;
	}

	public int getMaxPatients()
	{
		return this.MAXPATIENTS;
	}

	public int getMaxDoctors()
	{
		return this.MAXDOCTORS;
	}

	public ArrayList<Doctor> getDoctors()
	{
        return doctors;
	}
	
	public ArrayList<Patient> getPatients()
	{
        return patients;
	}
	
	public ArrayList<Appointment> getAppointments()
	{
        return appointments;
	}

}
