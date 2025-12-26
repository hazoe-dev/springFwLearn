package dev.hazoe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    @Value("26")
    private int age;
    private Computer com;
    @Autowired
    public Alien(@Qualifier("laptop") Computer com) {
        System.out.println("Alien object created..");
        this.com = com;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Computer getCom() {
        return com;
    }

    public void setCom(Computer com) {
        System.out.println("setter");
        this.com = com;
    }

    public void code() {
        System.out.println("Coding..");
        com.compile();
    }
}
