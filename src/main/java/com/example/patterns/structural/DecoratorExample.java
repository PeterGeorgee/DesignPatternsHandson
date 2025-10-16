
package com.example.patterns.structural;
/*
 Decorator - attach additional responsibilities to an object dynamically.
*/
interface Coffee { double cost(); String desc(); }
class SimpleCoffee implements Coffee { public double cost(){ return 2; } public String desc(){ return "Simple coffee"; } }
abstract class CoffeeDecorator implements Coffee {
    protected final Coffee coffee;
    CoffeeDecorator(Coffee coffee){ this.coffee = coffee; }
}
class Milk extends CoffeeDecorator {
    Milk(Coffee c){ super(c); }
    public double cost(){ return coffee.cost() + 0.5; }
    public String desc(){ return coffee.desc() + ", milk"; }
}
public class DecoratorExample {
    public static void main(String[] args){
        Coffee c = new Milk(new SimpleCoffee());
        System.out.println(c.desc() + " => " + c.cost());
    }
}
