<<<<<<< HEAD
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
=======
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
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
}