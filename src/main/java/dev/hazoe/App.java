package dev.hazoe;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

        Alien alien1 = (Alien) context.getBean("alien1");
        alien1.code();
        System.out.println(alien1.getAge());

        Alien alien2 = (Alien) context.getBean("alien2");
        alien2.code();
        System.out.println(alien2.getAge());

        Alien alien3 = (Alien) context.getBean("alien3");
        alien3.code();
        System.out.println(alien3.getAge());

    }
}
