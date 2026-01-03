package org.example.midtermretake;

import java.io.*;
import java.util.Scanner;

public class FileExample {

    public static void writeData(String filename) throws IOException {
        PrintWriter writer = new PrintWriter(filename);
        writer.println("Asif,0377520,90");
        writer.close();
    }

    public static void readData(String filename) throws IOException {
        Scanner scanner = new Scanner(new File(filename));
        while (scanner.hasNextLine()) {
            System.out.println(scanner.nextLine());
        }
        scanner.close();
    }

    public static void main(String[] args) throws IOException {
        writeData("file.txt");
        readData("file.txt");
    }
}
