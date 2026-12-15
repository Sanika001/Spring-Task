package Task13Debugging;

import java.util.Scanner;

public class MainStudent 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		Student s = new Student();
		
		System.out.println("Enter Student ID:");
		s.stuId = sc.nextInt();
		
		System.out.println("Enter Student Name:");
		s.stuName = sc.next();
		
		System.out.println("Student Maths Marks:");
		s.mathsMarks = sc.nextInt();
		
		System.out.println("Enter Science Marks:");
		s.scienceMarks = sc.nextInt();
		
		System.out.println("Enter English Marks:");
		s.englishMarks = sc.nextInt();
		
		s.calculateTotal();
		s.calculatePercentage();
		s.calculateGrade();
		s.displayResult();
		
		sc.close();
	}

}
