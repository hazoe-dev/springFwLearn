package dev.hazoe;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

        //alien1 bean is singleton scope
        // the object is loaded once when loading the context/container
        Alien obj1 = (Alien) context.getBean("alien1");
        obj1.age = 21;

        Alien obj2 = (Alien) context.getBean("alien1");
        boolean isTheSameObj = (obj2.age == obj1.age);
        System.out.println("Is the same reference object ? " + isTheSameObj
                + "(a1: " + obj1.age + "- a2: " + obj2.age + ")");


        //alien2 bean is prototype scope
        // the object is loaded when getBean() is called
        Alien a1 = (Alien) context.getBean("alien2");
        a1.age = 21;

        Alien a2 = (Alien) context.getBean("alien2");
        boolean isTheDifferentObj = (a1.age != a2.age);
        System.out.println("Is the different reference object ? " + isTheDifferentObj
                + "(a1: " + a1.age + "- a2: " + a2.age + ")");
    }
}
