package org.example.duck;

public  abstract class Duck {
   protected FlyBehavior flyBehavior;
   protected QuackBehavior quackBehavior;

    public Duck() {
    }

    public void setFlyBehaviour(FlyBehavior flyBehavior) {
        this.flyBehavior = flyBehavior;
    }

    public void setQuackBehaviour(QuackBehavior quackBehavior) {
        this.quackBehavior = quackBehavior;
    }

    public abstract void display();
    public abstract void swim();
    public  void performFly(){
        flyBehavior.fly();
    }
    public void performQuack(){
        quackBehavior.quack();
    }
}
