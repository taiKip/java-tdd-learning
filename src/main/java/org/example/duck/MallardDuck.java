package org.example.duck;

public class MallardDuck extends Duck{


    public MallardDuck() {
        flyBehavior = new FlyWithWings();
quackBehavior = new Quack();
    }

    @Override
    public void display() {
        System.out.println("I am a real mallard duck");
    }

    @Override
    public void swim() {

    }
}
