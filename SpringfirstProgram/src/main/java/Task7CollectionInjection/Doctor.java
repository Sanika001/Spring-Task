package Task7CollectionInjection;

public class Doctor 
{
	int doctorid;
	String doctorname;
	String specialization;
	double consltationFee;
	
	public Doctor(int doctorid, String doctorname, String specialization, double consltationFee) 
	{
		this.doctorid = doctorid;
		this.doctorname = doctorname;
		this.specialization = specialization;
		this.consltationFee = consltationFee;
	}
	
	
	public void displayDoctor() 
	{
        System.out.println("Doctor ID: " + doctorid);
        System.out.println("Doctor Name: " + doctorname);
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: " + consltationFee);
	}
	
}
