package com.lpu.Javatest3;
import java.util.*;
public class Question1 {
    public static void minmax(int[] number) {
        if (number == null || number.length == 0) {
            System.out.println("there is no value in the array or it is zero");
            return;
        }
        int min = number[0];
        int max = number[0];
        for (int i = 0; i < number.length; i++) {
            if (number[i] < min) {
                min = number[i];
            }
            if (number[i] > max) {
                max = number[i];
            }
        }

        System.out.println("the maximun number = " + min);
        System.out.println("the maximum number = " + max);
    }

   public  static void main() {
        Scanner chipi = new Scanner(System.in);
        System.out.println("enter the length of the array");
        int len = chipi.nextInt();
        if (len < 1) {
            System.out.println("Invalid Input");
        } else {
            int[] arr = new int[len];
            for (int i = 0; i < len; i++) {
                arr[i] = chipi.nextInt();
            }
            minmax(arr);
        }
    }
}
