package com.example.annotations;

import com.example.annotations.validation.ValidationTest;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== TEST ANNOTATIONS =====");
        AnnotationProcessor.main(args);

        System.out.println("\n===== TEST VALIDATION =====");
        ValidationTest.main(args);

        System.out.println("\n===== TEST LOGGABLE =====");
        LoggableTest.main(args);

        System.out.println("\n===== FIN DU PROGRAMME =====");
    }
}
