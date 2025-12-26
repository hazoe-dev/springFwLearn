package dev.hazoe;

public class Desktop implements Computer {

    @Override
    public void compile(){
        System.out.println("Compiling using a desktop.");
    }
}
