package com.checked_exception;

import java.io.FileReader;
import java.io.IOException;

public class Main {
	public static void main(String[] args) {

        try {
            FileReader file = new FileReader("test.txt"); 
            System.out.println("File opened successfully");
        }
        catch (IOException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}
