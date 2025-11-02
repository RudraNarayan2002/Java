package com.rudra;

import java.util.Scanner;

public class NestedSwitchCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int empId = sc.nextInt();
        String department = sc.next();

        switch(empId){
            case 1:
                System.out.println("Rudra Narayan");
                break;
            case 2:
                System.out.println("Aman Subudhi");
                break;
            case 3:
                switch (department){
                    case "IT":
                        System.out.println("IT department");
                        break;
                    case "Management":
                        System.out.println("Management department");
                        break;
                    default:
                        System.out.println("No department exists!");
                }
                break;
            default:
                System.out.println("Enter valid empId");
        }
    }
}
