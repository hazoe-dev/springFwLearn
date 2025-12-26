package dev.hazoe;

import dev.hazoe.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        Alien obj = context.getBean("alien1", Alien.class);
        System.out.println(obj.getAge());
        obj.code();

        Alien obj2 = context.getBean("alien2", Alien.class);
        System.out.println(obj2.getAge());
        obj2.code();

    }
}
