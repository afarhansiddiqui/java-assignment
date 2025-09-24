package assign2;

import java.util.ArrayList;
import java.util.Scanner;

public class MedicalClinicUserInterface 
{
	//declaration of variables
	private static final int ADD_PATIENT = 1;
	private static final int ADD_APPOINTMENT = 2;
	private static final int CANCEL_APPOINTMENT = 3;
	private static final int LIST_APPOINTMENTS = 4;
	private static final int QUIT = 5;

	MedicalClinic clinic;
	
	//Scanner class allows user to take input
	private Scanner in = new Scanner(System.in); 

	public static void main(String[] args)
	{
		new MedicalClinicUserInterface().menu();
	}
	
	public MedicalClinicUserInterface()
	{
		clinic = new MedicalClinic();
	}

	public void menu()
	{	
		int choice;

		//loops the menu until user decides to exit the program
		do{
			//prompts user for a selection from menu
			System.out.println("\nPlease make a choice: ");
			System.out.println("1. Enter a new patient");
			System.out.println("2. Make an appointment for a patient");
			System.out.println("3. Cancel an appointment for a patient");
			System.out.println("4. List all appointments");
			System.out.println("5. Quit");

			//takes input selected by user from menu
			choice = in.nextInt();

			//based on users choice the menu option is executed
			switch(choice)
			{
			case ADD_PATIENT: addPatient(); break;
			case ADD_APPOINTMENT: addAppointment(); break;
			case CANCEL_APPOINTMENT: cancelAppointment(); break;
			case LIST_APPOINTMENTS: listAppointments(); break;
			case 9: printPatients(); break;
			}

		}while(choice!=QUIT);

		//displays exit message
		System.out.println("Goodbye");
	}
	
	public void addPatient()
	{
		System.out.println("Enter first name: ");
		String firstName = in.next();
		System.out.println("Enter last name: ");
		String lastName = in.next();
		System.out.println("Enter health card number: ");
		int healthCardNumber = in.nextInt();
		System.out.println("Enter birth date DDMMYYYY: ");
		String birthDate = in.next();
		int day = Integer.parseInt(birthDate.substring(0,2));
		int month = Integer.parseInt(birthDate.substring(2,4));
		int year = Integer.parseInt(birthDate.substring(4,8));
		System.out.println("Enter the type of patient: ");
		System.out.println("1. Maternity Patient");
		System.out.println("2. OutPatient");
		System.out.println("3. Regular Patient");
		int patientType = in.nextInt();
		clinic.addPatient(lastName, firstName, healthCardNumber, new OurDate(day, month, year), patientType);
	}
	
	public void addAppointment()
	{
		System.out.println("Enter health card number: ");
		int healthCard = in.nextInt();
		printDoctors();
		System.out.println("Enter number for doctor selection: ");
		int docNum = in.nextInt();
		System.out.println("Enter desired appointment date DDMMYYYY: ");
		String desiredDate = in.next();
		int day = Integer.parseInt(desiredDate.substring(0,2));
		int month = Integer.parseInt(desiredDate.substring(2,4));
		int year = Integer.parseInt(desiredDate.substring(4,8));

		Patient selectedPatient = null;
		Patient p = new Patient("","", healthCard, new OurDate());
		ArrayList<Patient> ps = clinic.getPatients();
		for(int i=0; i<ps.size(); i++){
			if(ps.get(i).equals(p)){
				selectedPatient = ps.get(i);
				break;
			}
		}

		clinic.addAppointment(selectedPatient, clinic.getDoctors().get(docNum), new OurDate(day, month, year));
	}
	
	public void cancelAppointment()
	{
		System.out.println("Enter Health Card Number: ");
		int healthCard = in.nextInt();
		printDoctors();
		System.out.println("Enter number for doctor selection: ");
		int docNum = in.nextInt();
		System.out.println("Enter appointment date DDMMYYYY: ");
		String desiredDate = in.next();
		int day = Integer.parseInt(desiredDate.substring(0,2));
		int month = Integer.parseInt(desiredDate.substring(2,4));
		int year = Integer.parseInt(desiredDate.substring(4,8));
		
		Patient selectedPatient = null;
		Patient p = new Patient("","", healthCard, new OurDate());
		ArrayList<Patient> ps = clinic.getPatients();
		for(int i=0; i<ps.size(); i++){
			if(ps.get(i).equals(p)){
				selectedPatient = ps.get(i);
				break;
			}
		}
		Appointment a = new Appointment(selectedPatient, clinic.getDoctors().get(docNum), new OurDate(day, month, year));
		ArrayList<Appointment> as = clinic.getAppointments();
		for(int i=0; i<as.size(); i++)
		{
			if(as.get(i).equals(a)){
				clinic.getAppointments().remove((i));
				System.out.println("Appointment Cancelled");
			}
		}
		
	}
	
	public void listAppointments()
	{
		System.out.println(clinic.getAppointments().toString());
	}
	
	public void printDoctors()
	{
		ArrayList<Doctor> docs = clinic.getDoctors();
		
		for(int i=0; i<docs.size(); i++){
			Doctor doc = docs.get(i);
			System.out.println(i + ". " + doc.toString());
		}
	}
	
	public void printPatients()
	{
		System.out.println(clinic.getPatients().toString());
	}

}//end of class
