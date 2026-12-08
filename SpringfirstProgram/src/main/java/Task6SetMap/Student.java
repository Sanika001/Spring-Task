package Task6SetMap;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student 
{
	int studentid;
	String studentName;
	Set<String> subjects;
	List<String>  skills;
	Map<String, Integer> subjectMarks;
	String[] hobbies;
	
	public Student(int studentid, String studentName) 
	{
		this.studentid = studentid;
		this.studentName = studentName;
	}


	public void setSubjects(Set<String> subjects) 
	{
		this.subjects = subjects;
	}


	public void setSkills(List<String> skills) 
	{
		this.skills = skills;
	}

	public void setSubjectMarks(Map<String, Integer> subjectMarks) 
	{
		this.subjectMarks = subjectMarks;
	}

	public void setHobbies(String[] hobbies) 
	{
		this.hobbies = hobbies;
	}
	
	public void displayStudentdetails()
	{
		System.out.println("Student id:"+studentid);
		System.out.println("Studnet name:"+studentName);

		System.out.println("\nSubjects:");
		subjects.forEach(System.out::println);
		
		System.out.println("\nSkills:");
		skills.forEach(System.out::println);
		
		System.out.println("\nSubject Marks:");
		for(Map.Entry<String, Integer> entry : subjectMarks.entrySet())
		{
			System.out.println(entry);
		}
		
		System.out.println("\nHobbies:");
		for(String hop: hobbies)
		{
			System.out.println(hop);
		}
	}
	
	
	
	
	
	
	

}
