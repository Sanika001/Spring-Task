package Task7CollectionInjection;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Hospital
{
	String hospitalname;
	List<String> departments;
	Set<String> facilities;
	Map<Integer, Doctor> doctorDetails;
	
	public Hospital(String hospitalname, List<String> departments, Set<String> facilities,
			Map<Integer, Doctor> doctorDetails) 
	{
		this.hospitalname = hospitalname;
		this.departments = departments;
		this.facilities = facilities;
		this.doctorDetails = doctorDetails;
	}
	
	
	public void displayhospitaldetails()
	{
		System.out.println("===== HOSPITAL DETAILS =====");

        System.out.println("Hospital Name: " + hospitalname);

        System.out.println("\n===== DEPARTMENT DETAILS =====");

        for (String department : departments) 
        {
            System.out.println(department);
        }

        System.out.println("\n===== HOSPITAL FACILITIES =====");

        for (String facility : facilities) 
        {
            System.out.println(facility);
        }

        System.out.println("\n===== DOCTOR DETAILS =====");

        for (Map.Entry<Integer, Doctor> entry : doctorDetails.entrySet()) 
        {
            System.out.println("\nDoctor Map Key: " + entry.getKey());

            entry.getValue().displayDoctor();
        }
	}
	

}
