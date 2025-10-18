package ucu.edu.ua.com;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from anonymous class!");
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();

        runnable.run();

        List<String> fruits = Arrays.asList("Apple", "Banana", "Pi");

        Collections.sort(fruits);
        System.out.println(fruits);

        Collections.sort(fruits, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return Integer.compare(o1.length(), o2.length());
            }
        });

        System.out.println(fruits);


        Animal cat = new Animal(){
            @Override
            public void speak() {
                System.out.println("Meow");
            }

            public void move(){

            }
        };

        TestFunctionalInterface.testStaticMethod();

        TestFunctionalInterface tfi = new TestFunctionalInterface() {
                @Override
                public void testMethod() {
                    System.out.println("Hello from testMethod implementation!");
            };
        };

        tfi.testMethod();

        
    }
}