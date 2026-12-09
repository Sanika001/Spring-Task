package Task7CollectionInjection;

public class Faculty 
{
	int facultyid;
	String facultyname;
	String specialization;
	
	public void setFacultyid(int facultyid) 
	{
		this.facultyid = facultyid;
	}
	
	public void setFacultyname(String facultyname) 
	{
		this.facultyname = facultyname;
	}
	
	public void setSpecialization(String specialization)
	{
		this.specialization = specialization;
	}
	
	
	public void displayfaculty()
	{
		System.out.println("faculty id:"+facultyid);
		System.out.println("faculty name:"+facultyname);
		System.out.println("specialization:"+specialization);
	}
	
	

}
