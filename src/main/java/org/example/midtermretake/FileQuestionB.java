package org.example.midtermretake;

import java.io.*;

public class FileQuestionB {

    public static void writeData(String filename) throws IOException {
        FileWriter writer = new FileWriter(filename);
        writer.write("Asif|12345678|90\n");
        writer.close();
    }

    public static void readData(String filename) throws IOException {
        FileReader reader = new FileReader(filename);
        int ch;
        while ((ch = reader.read()) != -1) {
            System.out.print((char) ch);
        }
        reader.close();
    }

    public static void main(String[] args) throws IOException {
        writeData("file.txt");
        readData("file.txt");
    }
}


/*
 question C
If the data size becomes very large, buffered streams
 (e.g., BufferedReader and BufferedWriter) or database storage should be used to improve performance and memory efficiency.
*/

