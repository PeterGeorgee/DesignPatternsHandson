
package com.example.patterns.structural;
/*
 Facade - provide a simplified interface to a complex subsystem.
*/
class CPU { void freeze(){ System.out.println("freeze"); } void jump(long pos){ System.out.println("jump to " + pos); } void execute(){ System.out.println("execute"); } }
class Memory { void load(long pos, byte[] data){ System.out.println("load at " + pos); } }
class Disk { byte[] read(long l, int size){ System.out.println("read from disk"); return new byte[size]; } }

class ComputerFacade {
    private final CPU cpu = new CPU(); private final Memory mem = new Memory(); private final Disk disk = new Disk();
    public void start(){
        cpu.freeze();
        mem.load(0, disk.read(0, 1024));
        cpu.jump(0);
        cpu.execute();
    }
}
public class FacadeExample {
    public static void main(String[] args){
        ComputerFacade computer = new ComputerFacade();
        computer.start();
    }
}
