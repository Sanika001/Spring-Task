package Task12Collection_BeanLifeCycle;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainLibrary
{
    public static void main(String[] args)
    {
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext(
                "Task12Collection_BeanLifeCycle/application_Context.xml");

        Library l = context.getBean("library", Library.class);

        l.displayLibraryDetails();

        context.close();
    }
}