package com.mycompany.thenextproject;

import java.util.Scanner;

public class Thenextproject {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        float sum = 0;// مجموع الدرجات مع بعض
        float grade = 0; //درجه الطالب
        int count = 0;//عدد كم مره كتبت الدرجات
        boolean stop = true;
        while (stop) {
            System.out.println("enter number #" + (count + 1) + " :");
            grade = in.nextFloat();
            if (grade != -1) {
                sum += grade;
                count++;
            } else {
                stop = false;
            }
            if (count == 2) {
                System.out.println("press -1 to finish or write more ");
            }
        }
            System.out.println("\navg = " + sum / count);
            System.out.println("thanks :)");
            System.out.println("\nPress Enter to exit...");
           in.nextLine();
            in.nextLine();
        }

    }

