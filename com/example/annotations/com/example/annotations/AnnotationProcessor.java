
package com.example.annotations;

import java.lang.reflect.Method;

public class AnnotationProcessor {

    public static void processClass(Class<?> clazz) {

        System.out.println("Analyse de la classe : "
                + clazz.getName());

        if (clazz.isAnnotationPresent(Author.class)) {

            Author author = clazz.getAnnotation(Author.class);

            System.out.println("Auteur : " + author.name());
            System.out.println("Date : " + author.date());

        } else {
            System.out.println("Aucune annotation @Author trouvee.");
        }
    }

    public static void processMethods(Class<?> clazz) {

        System.out.println("\n--- Methodes annotees @Log ---");

        for (Method method : clazz.getDeclaredMethods()) {

            if (method.isAnnotationPresent(Log.class)) {

                Log log = method.getAnnotation(Log.class);

                System.out.println("Methode : " + method.getName());
                System.out.println("Message : " + log.message());
                System.out.println("Verbose : " + log.verbose());
            }
        }
    }

    public static void processBugs(Class<?> clazz) {

        System.out.println("\n--- Bugs detectes ---");

        Bug[] bugs = clazz.getAnnotationsByType(Bug.class);

        if (bugs.length == 0) {
            System.out.println("Aucun bug trouve.");
            return;
        }

        for (Bug bug : bugs) {
            System.out.println("ID : " + bug.id()
                    + " | Statut : " + bug.status()
                    + " | " + bug.description());
        }
    }

    public static void main(String[] args) {

        processClass(AnnotatedClass.class);
        processMethods(AnnotatedClass.class);
        processBugs(BuggyClass.class);
    }
}

