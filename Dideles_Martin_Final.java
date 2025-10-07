package lll;

import java.util.Scanner;
import java.text.DecimalFormat;

public class Dideles_Martin_Final {
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public static void main(String args[]) {
        float meters, grams, Fahrenheit;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Give kilometers: ");
        float km = scanner.nextFloat();
        meters = km * 1000;  
        
        System.out.print("Give kilograms: ");
        float kg = scanner.nextFloat();
        grams = kg * 1000;  
        
        System.out.print("Give Celsius: ");
        float C = scanner.nextFloat();
        Fahrenheit = (C * 9 / 5) + 32;  

        System.out.println("\n" + df.format(km) + " Kilometer(s) is equal to " + df.format(meters) + " Meter(s).");
        System.out.println(df.format(kg) + " Kilogram(s) is equal to " + df.format(grams) + " Gram(s).");
        System.out.println(df.format(C) + " Celsius is equal to " + df.format(Fahrenheit) + " Fahrenheit.");


        scanner.close();
    }
}
