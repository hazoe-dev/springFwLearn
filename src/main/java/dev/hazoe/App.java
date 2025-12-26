package dev.hazoe;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        System.out.println("---Finish loading context ---");

        Alien alien = (Alien) context.getBean("alien");
        alien.code();
        System.out.println(alien.getAge());
        System.out.println("---Finish loading alien bean ---");

        Desktop lazyDesktop = (Desktop) context.getBean("com2");
        System.out.println("---Finish loading lazy Desktop bean ---");

        Laptop nonLazyLaptop = (Laptop) context.getBean("com3");
        System.out.println("---Finish loading non lazy Laptop bean ---");

    }
}
