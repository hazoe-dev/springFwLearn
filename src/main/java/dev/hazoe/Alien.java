package dev.hazoe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    private int age;
    private Computer com;

    public Alien() {
        System.out.println("Alien object created..");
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

    @Autowired
    public void setCom(Computer com) {
        System.out.println("setter");
        this.com = com;
    }

    public void code() {
        System.out.println("Coding..");
        com.compile();
    }
}
