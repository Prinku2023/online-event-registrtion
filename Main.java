package com.example.app;
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Scrum Demo Project!");
        System.out.println("This project is managed using Scrum and tracked in Jira.");
        String[] tasks = {"Design UI", "Implement API", "Write Tests", "Fix Bugs"};

        System.out.println("\nCurrent Sprint Tasks:");
        for (String task : tasks) {
            System.out.println("- " + task);
        }
    }
}
