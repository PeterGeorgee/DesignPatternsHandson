
package com.example.patterns.structural;
/*
 Adapter - converts the interface of a class into another interface clients expect.
*/
interface EuropeanPlug { void powerOn(); }
class LocalSocket { public void providePower(){ System.out.println("Power provided"); } }
class Adapter implements EuropeanPlug {
    private final LocalSocket socket;
    public Adapter(LocalSocket s){ this.socket = s; }
    public void powerOn(){ socket.providePower(); }
}
public class AdapterExample {
    public static void main(String[] args){
        LocalSocket s = new LocalSocket();
        EuropeanPlug plug = new Adapter(s);
        plug.powerOn();
    }
}
