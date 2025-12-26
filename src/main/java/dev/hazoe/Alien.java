package dev.hazoe;

import org.springframework.stereotype.Component;

@Component
public class Alien {
    public Alien() {
        System.out.println("Alien object created..");
    }

    private int age;
    private Computer com;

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
        this.com = com;
    }

    public void code() {
        System.out.println("Coding..");
        com.compile();
    }
}
