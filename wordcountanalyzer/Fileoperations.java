/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.wordcountanalyzer;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author sc
 */
public class Fileoperations {

    public static String getfilepath(String pathName) throws FileNotFoundException {
        File file = new File(pathName);
        Scanner sc = new Scanner(file);
        String str = "";
        while (sc.hasNext()) {
            str = str + sc.nextLine() + " ";
        }
        return str.toLowerCase();
    }

    public static ArrayList<String> getStopWords(String PathName) throws FileNotFoundException {
        File file = new File(PathName);
        Scanner sc = new Scanner(file);
        ArrayList<String> StopWords = new ArrayList<>();
        while (sc.hasNext()) {
            String next = sc.next();
            StopWords.add(next);

        }
        return StopWords;
    }

}
