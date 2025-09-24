package assign2;

import java.util.Calendar;

public class OurDate 
{
		//declaration of variables
		private static final Calendar CALENDAR = Calendar.getInstance();
		private int day;
		private int month;
		private int year; 

		//default constructor
		public OurDate() 
		{
			this.day = CALENDAR.getInstance().DAY_OF_MONTH;
			this.month = CALENDAR.getInstance().MONTH;
			this.year = CALENDAR.getInstance().YEAR;
		}

		//constructor with parameters
		public OurDate(int day, int month, int year) 
		{
			this.setDay(day);
			this.setMonth(month);
			this.setYear(year);
		} 
		
		//method to get day
		public int getDay() 
		{   
			return day;  
		}
		
		//method to set day
		private void setDay(int day)
		{
			this.day = day;
		}
		
		//method to get month
		public int getMonth()
		{
			return month;
		}
		
		//method to set month
		private void setMonth(int month)
		{
			this.month = month;
		}
		
		//method to get year
		public int getYear()
		{
			return year;
		}
		
		//method to set year
		private void setYear(int year)
		{
			this.year = year;
		}
		
		//method to display date
		public String toString() 
		{
			return day + "/" + month + "/" + year;		
		} 

		@Override
		public boolean equals(Object obj)
		{
			OurDate oDate = (OurDate) obj;
			if (
				this.getDay()==oDate.getDay()
				&& this.getMonth() == oDate.getMonth()
				&& this.getYear() == oDate.getYear()
				){
				return true;
			}
			return false;
		}
		
		public int hashCode()
		{
			return this.hashCode();
		}
}
