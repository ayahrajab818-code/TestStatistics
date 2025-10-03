package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] scores = {90, 70, 80, 20, 50, 67, 95, 80, 72, 100};
        int highest = 0;
        int lowest = 100;
        int sum = 0;


        for (int score : scores) {
            sum += score;
            if (score > highest) highest = score;
            if (score < lowest) lowest = score;
        }
            float average = (float) sum / scores.length;
            System.out.println("The average " + average);
            System.out.println("The new highest " + highest);
            System.out.println("The new lowest " + lowest);


    }
}