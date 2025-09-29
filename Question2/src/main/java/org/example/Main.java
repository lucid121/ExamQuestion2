package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner input = new Scanner(System.in);


        System.out.print("Enter the cricketer name: ");
        String NameofBatsman = input.nextLine();

        System.out.print("Enter the stadium: ");
        String StadiumName = input.nextLine();

        System.out.print("Enter the total runs scored by " + NameofBatsman + " at " + StadiumName + ": ");
        int Runs = input.nextInt();


        CricketRunsScored report = new CricketRunsScored(NameofBatsman, StadiumName, Runs);

        report.printReport();

        input.close();
    }
}