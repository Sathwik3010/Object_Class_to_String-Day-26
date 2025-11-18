package com.codegnan.objectClass;

import java.lang.reflect.Method;

public class ObjectClassMethod {

    public static void main(String[] args) {

        Class<?> objectClass = Object.class;
        Method[] methods = objectClass.getDeclaredMethods();

        System.out.println("Methods declared in java.lang.Object:");
        int count = 0;

        for (Method method : methods) {
            count++;
            System.out.println(count + ". " + method.getName());
        }

        System.out.println("\nTotal methods declared in java.lang.Object: " + count);
    }
}
