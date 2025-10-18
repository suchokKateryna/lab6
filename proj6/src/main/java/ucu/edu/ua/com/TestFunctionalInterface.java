package ucu.edu.ua.com;

@FunctionalInterface
public interface TestFunctionalInterface {

    void testMethod(); 

    // void testMethod2();

    static void testStaticMethod(){
        System.out.println("Hello from static method!");
    }

    default void testDefaultMethod(){
        System.out.println("Hello from default method!");
    }
}
