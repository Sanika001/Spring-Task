<<<<<<< HEAD
package StaticNonStatic;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainBank {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("StaticNonStatic/applicationContext.xml");

        bank b = (bank) context.getBean("bank");
        
        b.welcome();
        b.openAccount();
        b.depositMoney();
        b.withdrawMoney();
        b.chechBalance();
    }
=======
package StaticNonStatic;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainBank {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("StaticNonStatic/applicationContext.xml");

        bank b = (bank) context.getBean("bank");
        
        b.welcome();
        b.openAccount();
        b.depositMoney();
        b.withdrawMoney();
        b.chechBalance();
    }
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
}