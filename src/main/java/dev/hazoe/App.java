package dev.hazoe;

import dev.hazoe.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        Desktop obj2 = context.getBean(Desktop.class);
        obj2.compile();

    }
}
