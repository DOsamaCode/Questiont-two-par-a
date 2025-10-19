/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.groupf.q2sacco;

/**
 *
 * @author osama
 */
import java.util.Scanner;

public class Q2SACCO {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        final double RATE = 0.05;  // 5% interest rate
        double principal, time, investment;
        int members;

        System.out.print("Enter number of teachers: ");
        members = input.nextInt();

        for (int i = 1; i <= members; i++) {
            System.out.print("Enter principal amount for teacher " + i + ": ");
            principal = input.nextDouble();

            System.out.print("Enter time in years for teacher " + i + ": ");
            time = input.nextDouble();

            investment = principal + (principal * RATE * time);

            System.out.println("Value of investment after " + time + " years: " + investment);
            System.out.println("-----------------------------");
        }
    }
}
