package Task12Collection_BeanLifeCycle;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainProduct
{
    public static void main(String[] args)
    {
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext(
                "Task12Collection_BeanLifeCycle/productContext.xml");

        ProductStore p = context.getBean("ProductStore", ProductStore.class);

        p.displayProducts();

        context.close();
    }
}