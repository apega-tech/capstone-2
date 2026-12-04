package com.pluralsight;

/**
 * Starts the Pica Pollo Chino POS application and hands control to UserInterface.
 */
public class Main {
    public static void main(String[] args) {
        UserInterface userInterface = new UserInterface();
        userInterface.display();
    }
    
}