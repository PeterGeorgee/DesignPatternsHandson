
package com.example.patterns.structural;
import java.util.*;
/*
 Flyweight - reduce memory usage by sharing as much data as possible with similar objects.
*/
class Glyph {
    private final char intrinsic;
    public Glyph(char c){ this.intrinsic = c; }
    public void draw(int extrinsicX){ System.out.println("draw '"+intrinsic+"' at "+extrinsicX); }
}
class GlyphFactory {
    private final Map<Character, Glyph> pool = new HashMap<>();
    public Glyph get(char c){ return pool.computeIfAbsent(c, Glyph::new); }
}
public class FlyweightExample {
    public static void main(String[] args){
        GlyphFactory f = new GlyphFactory();
        String text = "hello";
        for (int i=0;i<text.length();i++){
            f.get(text.charAt(i)).draw(i);
        }
    }
}
