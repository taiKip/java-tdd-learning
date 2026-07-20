package org.example;

import org.example.duck.Duck;
import org.example.duck.FlyRocketPowered;
import org.example.duck.MallardDuck;
import org.example.duck.ModelDuck;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performQuack();
        mallard.performFly();

        Duck model = new ModelDuck();
        model.performFly();
        model.setFlyBehaviour(new FlyRocketPowered());
        model.performFly();
    }
}