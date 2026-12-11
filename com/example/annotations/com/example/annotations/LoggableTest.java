
package com.example.annotations;

public class LoggableTest {

    public static void main(String[] args) {

        CalculService service = new CalculServiceImpl();

        CalculService proxy = LoggerProxy.createProxy(
                CalculService.class,
                service
        );

        proxy.effectuerCalcul();
    }
}

