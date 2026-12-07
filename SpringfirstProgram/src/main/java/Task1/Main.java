package Task1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext(
                        "Task1/application-context.xml");

        employee bean =
                context.getBean("emp", employee.class);

        System.out.println(bean);
    }
}