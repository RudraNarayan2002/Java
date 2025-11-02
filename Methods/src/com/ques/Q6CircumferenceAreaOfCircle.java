package com.ques;

import java.util.Scanner;

public class Q6CircumferenceAreaOfCircle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the radius to find circumference and area of the circle: ");
        double r = in.nextInt();
        double circumference = Circumference(r);
        double area = Area(r);

        System.out.println("Circumference of the circle is: " + circumference);
        System.out.println("Area of the circle is: " + area);
    }
    static double Circumference(double r){
        double circ;
        circ = 2 * Math.PI * r;
        return circ;
    }
    static double Area(double r){
        double ar;
        ar = Math.PI * Math.pow(r, 2);
        return ar;
    }
}
