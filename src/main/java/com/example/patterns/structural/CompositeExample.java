
package com.example.patterns.structural;
import java.util.*;
/*
 Composite - compose objects into tree structures to represent part-whole hierarchies.
*/
interface Component { void show(int depth); }
class Leaf implements Component {
    private final String name;
    Leaf(String name){ this.name = name; }
    public void show(int depth){ System.out.println("  ".repeat(depth) + name); }
}
class Composite implements Component {
    private final String name; private final List<Component> children = new ArrayList<>();
    Composite(String name){ this.name = name; }
    public void add(Component c){ children.add(c); }
    public void show(int depth){
        System.out.println("  ".repeat(depth) + name);
        for (Component c: children) c.show(depth+1);
    }
}
public class CompositeExample {
    public static void main(String[] args){
        Composite root = new Composite("root");
        root.add(new Leaf("leaf1"));
        Composite branch = new Composite("branch");
        branch.add(new Leaf("leaf2"));
        root.add(branch);
        root.show(0);
    }
}
