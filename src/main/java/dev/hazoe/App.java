package dev.hazoe;

import dev.hazoe.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // method name is the same as bean name
        Desktop desktop = context.getBean("desktop", Desktop.class);
        desktop.compile();

        Desktop desktop1 = context.getBean("desktop", Desktop.class);
        desktop1.compile();


    }
}
