package com.iispl.BasicProgramming;
import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;
public class Q19DateDifference {
    public static void findDateDifference(LocalDate date1, LocalDate date2) {
        if (date1.isAfter(date2)) {
            LocalDate temp = date1;
            date1 = date2;
            date2 = temp;
        }

        Period period = Period.between(date1, date2);
        System.out.println(period.getYears() + " Years "
            + period.getMonths() + " Months "
            + period.getDays() + " Days");
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first date (yyyy-mm-dd): ");
        LocalDate date1 = LocalDate.parse(sc.nextLine());

        System.out.println("Enter second date (yyyy-mm-dd): ");
        LocalDate date2 = LocalDate.parse(sc.nextLine());

        findDateDifference(date1, date2);
    }
}

