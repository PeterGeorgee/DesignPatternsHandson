
package com.example.patterns.structural;
/*
 Bridge - decouple an abstraction from its implementation so they can vary independently.
*/
interface Renderer { void renderCircle(int radius); }
class VectorRenderer implements Renderer { public void renderCircle(int radius){ System.out.println("Drawing vector circle of radius " + radius); } }
class RasterRenderer implements Renderer { public void renderCircle(int radius){ System.out.println("Drawing raster circle of radius " + radius); } }

abstract class Shape {
    protected Renderer renderer;
    protected Shape(Renderer renderer){ this.renderer = renderer; }
    public abstract void draw();
}

class Circle extends Shape {
    private int radius;
    public Circle(Renderer renderer, int radius){ super(renderer); this.radius = radius; }
    public void draw(){ renderer.renderCircle(radius); }
}

public class BridgeExample {
    public static void main(String[] args){
        Shape vector = new Circle(new VectorRenderer(), 5);
        Shape raster = new Circle(new RasterRenderer(), 7);
        vector.draw(); raster.draw();
    }
}
