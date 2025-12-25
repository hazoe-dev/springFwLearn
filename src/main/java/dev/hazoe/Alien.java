package dev.hazoe;

public class Alien {
    private int age;
    private Laptop lap;

    public Alien() {
        System.out.println("Alien object created.. ");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("Age Setter is called..");
        this.age = age;
    }

    public Laptop getLap() {
        return lap;
    }

    public void setLap(Laptop lap) {
        System.out.println("Laptop Setter is called..");
        this.lap = lap;
    }

    public void code() {
        System.out.println("Coding..");
        lap.compile();
    }
}
