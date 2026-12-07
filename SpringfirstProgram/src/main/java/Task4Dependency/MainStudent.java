package Task4Dependency;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainStudent
{
    public static void main(String[] args)
    {
        ClassPathXmlApplicationContext context =
        new ClassPathXmlApplicationContext("Task4Dependency/applicationContext.xml");

        studentAdd student = context.getBean("student", studentAdd.class);

        System.out.println("Total Marks: " + student.findTotal());

        System.out.println("Average: " + student.findAverage());

        student.findGrade();

        student.printDetail();

        context.close();
    }
}