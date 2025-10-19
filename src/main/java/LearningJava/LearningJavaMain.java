package LearningJava;

import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

/**
 * NOTE
 * System.out.println("Hello, World!");
 * System.out is an object. It is an instance of a class called PrintStream.
 * The PrintStream class has methods println, print, and so on. These
 * methods are called instance methods because they operate on objects, or
 * instances, of the class.
 */

enum Weekday { MONDAY, TUESDAY, WEDNESDAY,
    THURSDAY, FRIDAY,
    SATURDAY, SUNDAY };

public class LearningJavaMain {


    public static void main(String[] args) throws IOException {
        System.out.println(Integer.MIN_VALUE );
        System.out.println(Integer.MAX_VALUE);
        long longInteger = 4000000000L;
        int underscoreInt = 1_000_000;
        Random generator = new Random();
        int in = System.in.read() ;
    }
}
