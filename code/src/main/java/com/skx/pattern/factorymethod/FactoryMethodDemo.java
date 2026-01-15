package com.skx.pattern.factorymethod;

public class FactoryMethodDemo {
    public static void main(String[] args) {
        Creator creatorA = new ConcreteCreatorA();
        Product productA = creatorA.create();
        System.out.println(productA.use());

        Creator creatorB = new ConcreteCreatorB();
        Product productB = creatorB.create();
        System.out.println(productB.use());
    }
}
