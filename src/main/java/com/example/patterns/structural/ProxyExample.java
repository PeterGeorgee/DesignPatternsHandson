
package com.example.patterns.structural;
/*
 Proxy - provide a surrogate or placeholder for another object to control access to it.
*/
interface Image { void display(); }
class RealImage implements Image {
    private final String filename;
    public RealImage(String fn){ this.filename = fn; loadFromDisk(); }
    private void loadFromDisk(){ System.out.println("Loading " + filename); }
    public void display(){ System.out.println("Displaying " + filename); }
}
class ImageProxy implements Image {
    private final String filename; private RealImage real;
    public ImageProxy(String fn){ this.filename = fn; }
    public void display(){
        if (real == null) real = new RealImage(filename);
        real.display();
    }
}
public class ProxyExample {
    public static void main(String[] args){
        Image img = new ImageProxy("photo.jpg");
        img.display(); // loads
        img.display(); // cached
    }
}
