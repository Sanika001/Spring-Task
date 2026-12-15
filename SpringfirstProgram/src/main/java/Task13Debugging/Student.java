package Task13Debugging;

public class Student 
{
	int stuId;
	String stuName;
	int mathsMarks;
	int scienceMarks;
	int englishMarks;
	
	int total;
	double percentage;
	String grade;
	String result;
	
	void calculateTotal()
	{
		total = mathsMarks + scienceMarks + englishMarks;
	}
	
	void calculatePercentage()
	{
		percentage = total / 3.0;
	}
	
	void calculateGrade()
	{
		if(mathsMarks < 35 || scienceMarks < 35 || englishMarks < 35)
		{
			grade = "F";
			result = "FAIL";
		}
		else if(percentage >= 90)
		{
			grade = "+A";
			result = "PASS";
		}
		else if(percentage >=75)
		{
			grade = "A";
			result = "PASS";
		}
		else if(percentage >= 60)
		{
			grade = "B";
			result = "PASS";
		}
		else
		{
			grade = "C";
			result ="PASS";
		}
	}
	
	void displayResult()
	{
		System.out.println("Student Id:"+stuId);
		System.out.println("Student Name:"+stuName);
		System.out.println("Total Marks:"+total);
		System.out.println("Percentage:"+percentage + "%");
		System.out.println("Grade:"+grade);
		System.out.println("Result:"+result);
	}
}
