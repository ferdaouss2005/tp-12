
package com.example.annotations;

import java.lang.reflect.*;

public class LoggerProxy {

    @SuppressWarnings("unchecked")
    public static <T> T createProxy(Class<T> interfaceClass, T target) {

        return (T) Proxy.newProxyInstance(
            interfaceClass.getClassLoader(),
            new Class<?>[]{interfaceClass},

            (proxy, method, args) -> {

                Method targetMethod = target.getClass().getMethod(
                    method.getName(),
                    method.getParameterTypes()
                );

                Loggable log = targetMethod.getAnnotation(Loggable.class);

                if (log == null) {
                    return method.invoke(target, args);
                }

                long debut = System.currentTimeMillis();

                try {
                    return method.invoke(target, args);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } finally {

                    long fin = System.currentTimeMillis();

                    System.out.println(log.prefix()
                            + " - Methode : " + method.getName());

                    System.out.println("Heure : "
                            + new java.util.Date(debut));

                    System.out.println("Duree : "
                            + (fin - debut) + " ms");
                }
            }
        );
    }
}
