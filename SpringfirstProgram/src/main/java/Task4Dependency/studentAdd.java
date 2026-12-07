<<<<<<< HEAD
package Task4Dependency;

public class studentAdd
{
    private String name;
    private int rollNumber;

    private int math_Marks;
    private int science_Marks;
    private int english_Marks;
    private int PHE_Marks;
    private int nativLang_Marks;

    private int average;
    private String grade;

    private address address;

    // Setters

    public void setName(String name)
    {
        this.name = name;
    }

    public void setRollNumber(int rollNumber)
    {
        this.rollNumber = rollNumber;
    }

    public void setMath_Marks(int math_Marks)
    {
        this.math_Marks = math_Marks;
    }

    public void setScience_Marks(int science_Marks)
    {
        this.science_Marks = science_Marks;
    }

    public void setEnglish_Marks(int english_Marks)
    {
        this.english_Marks = english_Marks;
    }

    public void setPHE_Marks(int PHE_Marks)
    {
        this.PHE_Marks = PHE_Marks;
    }

    public void setNativLang_Marks(int nativLang_Marks)
    {
        this.nativLang_Marks = nativLang_Marks;
    }

    public void setAddress(address address)
    {
        this.address = address;
    }

    // Getters

    public String getName()
    {
        return name;
    }

    public int getRollNumber()
    {
        return rollNumber;
    }

    public int getMath_Marks()
    {
        return math_Marks;
    }

    public int getScience_Marks()
    {
        return science_Marks;
    }

    public int getEnglish_Marks()
    {
        return english_Marks;
    }

    public int getPHE_Marks()
    {
        return PHE_Marks;
    }

    public int getNativLang_Marks()
    {
        return nativLang_Marks;
    }

    public int getAverage()
    {
        return average;
    }

    public String getGrade()
    {
        return grade;
    }

    public address getAddress()
    {
        return address;
    }

    // Find Total

    public int findTotal()
    {
        return math_Marks + science_Marks +
               english_Marks + PHE_Marks + nativLang_Marks;
    }

    // Find Average

    public int findAverage()
    {
        average = findTotal() / 5;
        return average;
    }

    // Find Grade

    public void findGrade()
    {
        int total = findTotal();

        if(total < 180)
        {
            grade = "";
            System.out.println("Student fail");
        }
        else if(average >= 90 && average <= 100)
        {
            grade = "A+";
        }
        else if(average >= 70 && average <= 89)
        {
            grade = "A";
        }
        else if(average >= 60 && average <= 69)
        {
            grade = "B";
        }
        else
        {
            grade = "C";
        }
    }

    // Print Details

    public void printDetail()
    {
        System.out.println("\n----- STUDENT RESULT -----");

        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);

        System.out.println("Math Marks: " + math_Marks);
        System.out.println("Science Marks: " + science_Marks);
        System.out.println("English Marks: " + english_Marks);
        System.out.println("PHE Marks: " + PHE_Marks);
        System.out.println("Native Language Marks: " + nativLang_Marks);

        System.out.println("Total: " + findTotal());
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);

        System.out.println("\n----- ADDRESS DETAILS -----");

        System.out.println("House Number: " + address.getHouseNumber());
        System.out.println("Street: " + address.getStreet());
        System.out.println("City: " + address.getCity());
        System.out.println("State: " + address.getState());
        System.out.println("Pin Code: " + address.getPinCode());
    }
=======
package Task4Dependency;

public class studentAdd
{
    private String name;
    private int rollNumber;

    private int math_Marks;
    private int science_Marks;
    private int english_Marks;
    private int PHE_Marks;
    private int nativLang_Marks;

    private int average;
    private String grade;

    private address address;

    // Setters

    public void setName(String name)
    {
        this.name = name;
    }

    public void setRollNumber(int rollNumber)
    {
        this.rollNumber = rollNumber;
    }

    public void setMath_Marks(int math_Marks)
    {
        this.math_Marks = math_Marks;
    }

    public void setScience_Marks(int science_Marks)
    {
        this.science_Marks = science_Marks;
    }

    public void setEnglish_Marks(int english_Marks)
    {
        this.english_Marks = english_Marks;
    }

    public void setPHE_Marks(int PHE_Marks)
    {
        this.PHE_Marks = PHE_Marks;
    }

    public void setNativLang_Marks(int nativLang_Marks)
    {
        this.nativLang_Marks = nativLang_Marks;
    }

    public void setAddress(address address)
    {
        this.address = address;
    }

    // Getters

    public String getName()
    {
        return name;
    }

    public int getRollNumber()
    {
        return rollNumber;
    }

    public int getMath_Marks()
    {
        return math_Marks;
    }

    public int getScience_Marks()
    {
        return science_Marks;
    }

    public int getEnglish_Marks()
    {
        return english_Marks;
    }

    public int getPHE_Marks()
    {
        return PHE_Marks;
    }

    public int getNativLang_Marks()
    {
        return nativLang_Marks;
    }

    public int getAverage()
    {
        return average;
    }

    public String getGrade()
    {
        return grade;
    }

    public address getAddress()
    {
        return address;
    }

    // Find Total

    public int findTotal()
    {
        return math_Marks + science_Marks +
               english_Marks + PHE_Marks + nativLang_Marks;
    }

    // Find Average

    public int findAverage()
    {
        average = findTotal() / 5;
        return average;
    }

    // Find Grade

    public void findGrade()
    {
        int total = findTotal();

        if(total < 180)
        {
            grade = "";
            System.out.println("Student fail");
        }
        else if(average >= 90 && average <= 100)
        {
            grade = "A+";
        }
        else if(average >= 70 && average <= 89)
        {
            grade = "A";
        }
        else if(average >= 60 && average <= 69)
        {
            grade = "B";
        }
        else
        {
            grade = "C";
        }
    }

    // Print Details

    public void printDetail()
    {
        System.out.println("\n----- STUDENT RESULT -----");

        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);

        System.out.println("Math Marks: " + math_Marks);
        System.out.println("Science Marks: " + science_Marks);
        System.out.println("English Marks: " + english_Marks);
        System.out.println("PHE Marks: " + PHE_Marks);
        System.out.println("Native Language Marks: " + nativLang_Marks);

        System.out.println("Total: " + findTotal());
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);

        System.out.println("\n----- ADDRESS DETAILS -----");

        System.out.println("House Number: " + address.getHouseNumber());
        System.out.println("Street: " + address.getStreet());
        System.out.println("City: " + address.getCity());
        System.out.println("State: " + address.getState());
        System.out.println("Pin Code: " + address.getPinCode());
    }
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
}