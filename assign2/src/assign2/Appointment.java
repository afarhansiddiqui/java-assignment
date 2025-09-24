package assign2;

public class Appointment 
{
		//declaration of variables
		Doctor doctor;
		Patient patient;
		OurDate appointmentDate;

		//default constructor
		public Appointment()
		{
			this.doctor = null;
			this.patient = null;
			this.appointmentDate = null;
		}
		
		public Appointment(Patient patient, Doctor doctor, OurDate appointmentDate)
		{
			setPatient(patient);
			setDoctor(doctor);
			setAppointmentDate(appointmentDate);
		}

		//method to get doctor
		public Doctor getDoctor() 
		{   
			return doctor;  
		}

		//method to set doctor
		public void setDoctor(Doctor doctor)
		{
			this.doctor = doctor;
		}

		//method to get patient
		public Patient getPatient()
		{
			return patient;
		}

		//method to set patient
		private void setPatient(Patient patient)
		{
			this.patient = patient;
		}

		//method to get appointment date
		public OurDate getAppointmentDate()
		{
			return appointmentDate;
		}

		//method to set appointment date
		private void setAppointmentDate(OurDate aDate)
		{
			this.appointmentDate = aDate;
		}

		//method to display appointment information
		public String toString() 
		{
			return "appointments=" + "day=" + appointmentDate.getDay() + ", " + "month=" + appointmentDate.getMonth() + ", " 
		+ "year=" + appointmentDate.getYear() + ", " + "doctor=" + doctor.getLastName() + ", " + doctor.getFirstName() + ", " + doctor.getSpecialty() + ", Patient: " + patient.toString();		
		} 
		
		@Override
		public boolean equals(Object obj)
		{
			Appointment a = (Appointment) obj;
			if(
					this.getPatient().equals(a.getPatient())
			&& this.getDoctor().equals(a.getDoctor())		
			&& this.getAppointmentDate().equals(a.getAppointmentDate())	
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
