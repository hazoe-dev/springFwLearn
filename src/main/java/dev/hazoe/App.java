package dev.hazoe;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        System.out.println("---Finish loading context ---");

        Alien alien = context.getBean(Alien.class);
        alien.code();
        System.out.println(alien.getAge());

        // if there are more than 2 matching beans -> use primary type: laptop or desktop
        Computer computer = context.getBean(Computer.class);

        Computer computer1 = context.getBean(Laptop.class);
        Desktop desktop = context.getBean(Desktop.class);
    }
}
