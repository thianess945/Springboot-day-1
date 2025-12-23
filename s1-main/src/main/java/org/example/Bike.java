package org.example;

public class Bike {
    private int age;

    public Bike(int age, int roll, Vehicle v) {
        this.age = age;
        this.roll = roll;
        this.v = v;
    }

    private int roll;

    private Vehicle v;




    public void run(){
        v.start();

    }
}
