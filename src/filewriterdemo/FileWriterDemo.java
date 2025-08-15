/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filewriterdemo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author 344_
 */
public class FileWriterDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        String filename;
        String friendname;
        int numfriend;
        Scanner scan = new Scanner(System.in);
        System.out.print("How many Friends do you have?: ");
        numfriend = scan.nextInt();
        scan.nextLine();
        System.out.println("Enter file name : ");
        filename = scan.nextLine();
        FileWriter fwriter = new FileWriter(filename);
        PrintWriter outputflie = new PrintWriter(fwriter);
        for(int x = 1;x <= numfriend;x++){
            System.out.print("Enter your name friend's name "+x);
            friendname = scan.next();
            outputflie.println(friendname);
        }
        outputflie.close();
        System.out.println("Data written to file...");
        FileReader freader = new FileReader(filename);
        BufferedReader inputFile = new BufferedReader(freader);
        String str = inputFile.readLine();
        while(str!= null){
            System.out.println(str);
            str = inputFile.readLine();
        }
        inputFile.close();
    }
    
    
}
