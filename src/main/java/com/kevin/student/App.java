package com.kevin.student;

public class App {

    public static String checkResult(int marks) {
        return marks >= 40 ? "PASS" : "FAIL";
    }

    public static void main(String[] args) {
        System.out.println("Student Result App Running...");
        System.out.println("Marks: 75");
        System.out.println("Result: " + checkResult(75));

        try {
            Thread.sleep(Long.MAX_VALUE);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}