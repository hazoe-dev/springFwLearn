package dev.hazoe;

public class Alien {
    static int id = 0;
    int age;
    public Alien() {
        id++;
        System.out.println("Alien object created: "+id);
    }

    public void code() {
        System.out.println("Code..");
    }
}
