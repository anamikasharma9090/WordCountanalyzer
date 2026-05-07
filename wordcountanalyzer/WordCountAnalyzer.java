package com.mycompany.wordcountanalyzer;

import java.io.FileNotFoundException;
import java.util.*;

public class WordCountAnalyzer {

    public static void main(String[] args) throws FileNotFoundException {
        String inputText = Fileoperations.getfilepath("D:\\Input.txt");
        System.out.println("*****************INPUT FILE *********************");
        System.out.println(inputText);
        System.out.println("*******************AFTER REMOVING SYMBOLS**********************");
        inputText = DataCleaning.RemoveSymbols(inputText);
        System.out.println(inputText);
        System.out.println("*******************AFTER REMOVING STOPWORDS*********************");
        inputText = DataCleaning.RemoveStopWords(inputText, "D:\\StopWords.txt");
        System.out.println(inputText);
        ArrayList<String> wordlist = UserOperations.getTotalWords(inputText);
        System.out.println("**************************WORD LIST ****************************");
        UserOperations.printList(wordlist);
        System.out.println("*****************************UNIQUE WORDLIST********************");
        TreeSet<String> Uniquewords = UserOperations.getUniqueWords(wordlist);
        UserOperations.printList(Uniquewords);
        TreeSet<String> UniqueWordList = UserOperations.getUniqueWords(wordlist);
        UserOperations.printList(UniqueWordList);
        System.out.println(UniqueWordList);
        String wordCount[][] = UserOperations.getWordCount(wordlist, UniqueWordList);
        UserOperations.printList(wordCount);
        System.out.println("********** Top5 **********");
        String top5[][] = UserOperations.getTop5(wordCount);
        UserOperations.printList(top5);
        System.out.println("********** Top10 **********");
        String top10[][] = UserOperations.getToptop10(wordCount);
        UserOperations.printList(top10);
        System.out.println("********** Bottom 5 **********");
        String bottom5[][] = UserOperations.getBottom5(wordCount);
        UserOperations.printList(bottom5);
        System.out.println("********** Bottom 10 **********");
        String bottom10[][] = UserOperations.getBottom10(wordCount);
        UserOperations.printList(bottom10);
        System.out.println("********** Alphabet Count **********");
        char charCount[][] = UserOperations.getCharCount(inputText);
        UserOperations.print(charCount);
        System.out.println("********** Top5 Char **********");
        char top5char[][] = UserOperations.getTop5Char(charCount);
        UserOperations.print(top5char);
        System.out.println("********** Top10 **********");
        char top10Char[][] = UserOperations.getTop10Char(charCount);
        UserOperations.print(top10Char);
        System.out.println("********** Bottom5 **********");
        char bottom5Char[][] = UserOperations.getBottom5(charCount);
        UserOperations.print(bottom5Char);
        System.out.println("********** Bottom 10 **********");
        char bottom10Char[][] = UserOperations.getBottom10(charCount);
        UserOperations.print(bottom10Char);
    }
}
