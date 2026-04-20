package com.plurasight;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String goldilocks = "src/main/java/com/plurasight/goldilocks.txt";
        String hanselAndGretel = "src/main/java/com/plurasight/hansel_and_gretel.txt";
        String maryHadALittleLamb = "src/main/java/com/plurasight/mary_had_a_little_lamb.txt";
        System.out.println("Enter name of the story: ");
        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.nextLine();
        switch (userInput) {
            case "goldilocks.txt":
                readFile(goldilocks);
                break;
            case "hansel_and_gretel.txt":
                readFile(hanselAndGretel);
                break;
            case "mary_had_a_little_lamb.txt":
                readFile(maryHadALittleLamb);
                break;
        }


    }

    public static void readFile(String filePath){
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath));
            String fileInput = "";
            int lineCount = 1;
            while((fileInput = bufferedReader.readLine()) !=null){
                System.out.println(lineCount + ". " + fileInput);
                lineCount++;
            }bufferedReader.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}