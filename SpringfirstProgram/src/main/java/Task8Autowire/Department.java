package Task8Autowire;

public class Department 
{
	int deptid;
	String deptname;
	
	public void setDeptid(int deptid) 
	{
		this.deptid = deptid;
	}
	public void setDeptname(String deptname)
	{
		this.deptname = deptname;
	}
	
	
	@Override
	public String toString() {
		return "Department [deptid=" + deptid + ", deptname=" + deptname + "]";
	}
	
	

}
