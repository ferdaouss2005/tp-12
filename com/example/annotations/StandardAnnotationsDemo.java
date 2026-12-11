
package com.example.annotations;

public class StandardAnnotationsDemo {

    @Deprecated
    public void ancienneMethode() {
        System.out.println("Methode obsolete");
    }

    @Override
    public String toString() {
        return "StandardAnnotationsDemo";
    }

    public static void main(String[] args) {
        StandardAnnotationsDemo demo =
                new StandardAnnotationsDemo();

        demo.ancienneMethode();
        System.out.println(demo);
    }
}
