
package com.example.annotations;

public class CalculServiceImpl implements CalculService {

    @Override
    @Loggable(prefix = "EXECUTION")
    public void effectuerCalcul() {

        System.out.println("Calcul en cours...");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Calcul termine.");
    }
}
