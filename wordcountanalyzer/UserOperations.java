package com.mycompany.wordcountanalyzer;

import java.util.*;

public class UserOperations {

    public static ArrayList<String> getTotalWords(String Input) {
        ArrayList<String> InputList = new ArrayList<>();
        String str[] = Input.split(" ");
        for (String string : str) {
            InputList.add(string);

        }
        return InputList;

    }

    public static TreeSet<String> getUniqueWords(ArrayList<String> InputList) {
        return new TreeSet<>(InputList);
    }
    public static String[][] getWordCount(ArrayList<String> WordList,TreeSet<String> UniqueWordlist){
        String [][] WordCount=new String[UniqueWordlist.size()][2];
        int row=0;
        for (String strings : UniqueWordlist) {
            WordCount[row][0]=strings;
            WordCount[row][1]=String.valueOf(Collections.frequency(WordList, strings));
            row++;
        }
        return WordCount;
    }
public static void printList(Collection<String> list){
    for (String string : list) {
        System.out.println(string);
    }
    
}
public static void printList(String [][] wordCount){
    for (String[] strings : wordCount) {
        System.out.println(strings[0]+" "+ strings[1]); 
    }
}
    
    public static String[][] descendingOrder(String[][] list) {
        for (int row = 0; row < list.length; row++) {
            for (int j = row + 1; j < list.length; j++) {
                int value1 = Integer.parseInt(list[row][1]);
                int value2 = Integer.parseInt(list[j][1]);

                if (value1 < value2) {
                    String temp = list[row][0];
                    list[row][0] = list[j][0];
                    list[j][0] = temp;

                    temp = list[row][1];
                    list[row][1] = list[j][1];
                    list[j][1] = temp;
                }

            }
        }
        return list;
    }

    public static String[][] getTop5(String[][] wordList) {
        String top5[][] = new String[5][2];
        for (int i = 0; i < 5; i++) {
            top5[i][0] = wordList[i][0];
            top5[i][1] = wordList[i][1];
        }
        return top5;
    }

    public static String[][] getToptop10(String[][] wordList) {
        String top10[][] = new String[10][2];
        for (int i = 0; i < 10; i++) {
            top10[i][0] = wordList[i][0];
            top10[i][1] = wordList[i][1];
        }
        return top10;
    }

    public static String[][] ascendingOrder(String[][] list) {
        for (int row = 0; row < list.length; row++) {
            for (int j = row + 1; j < list.length; j++) {
                int value1 = Integer.parseInt(list[row][1]);
                int value2 = Integer.parseInt(list[j][1]);

                if (value1 > value2) {
                    String temp = list[row][0];
                    list[row][0] = list[j][0];
                    list[j][0] = temp;

                    temp = list[row][1];
                    list[row][1] = list[j][1];
                    list[j][1] = temp;
                }

            }
        }
        return list;
    }

    public static String[][] getBottom5(String[][] wordList) {
        wordList = ascendingOrder(wordList);
        String bottom5[][] = new String[5][2];
        for (int i = 0; i < 5; i++) {
            bottom5[i][0] = wordList[i][0];
            bottom5[i][1] = wordList[i][1];
        }
        return bottom5;
    }

    public static String[][] getBottom10(String[][] wordList) {
        wordList = ascendingOrder(wordList);
        String bottom10[][] = new String[10][2];
        for (int i = 0; i < 10; i++) {
            bottom10[i][0] = wordList[i][0];
            bottom10[i][1] = wordList[i][1];
        }
        return bottom10;
    }

    public static char[][] getCharCount(String input) {
        char inputArray[] = input.toCharArray();
        ArrayList<Character> inputList = new ArrayList<>();
        for (char c : inputArray) {
            inputList.add(c);
        }

        ArrayList<Character> alphabetList = new ArrayList<>();
        for (int i = 97; i <= 122; i++) {
            alphabetList.add((char) i);
        }

        char charCount[][] = new char[26][2];
        int row = 0;

        for (Character character : alphabetList) {
            int count = Collections.frequency(inputList, character);
            charCount[row][0] = character;
            charCount[row][1] = (char) count;
            row++;
        }
        return charCount;
    }

    public static void print(char[][] charCount) {
        for (char c[] : charCount) {
            System.out.println(c[0] + " " + (int) c[1]);
        }
    }

    public static char[][] descendingOrder(char[][] list) {
        for (int row = 0; row < list.length; row++) {
            for (int j = row + 1; j < list.length; j++) {
                int value1 = (int) list[row][1];
                int value2 = (int) list[j][1];

                if (value1 < value2) {
                    char temp = list[row][0];
                    list[row][0] = list[j][0];
                    list[j][0] = temp;

                    temp = list[row][1];
                    list[row][1] = list[j][1];
                    list[j][1] = temp;
                }

            }
        }
        return list;
    }

    public static char[][] getTop5(char[][] wordList) {
        char top5[][] = new char[5][2];
        for (int i = 0; i < 5; i++) {
            top5[i][0] = wordList[i][0];
            top5[i][1] = wordList[i][1];
        }
        return top5;
    }

    public static char[][] getToptop10(char[][] wordList) {
        char top10[][] = new char[10][2];
        for (int i = 0; i < 10; i++) {
            top10[i][0] = wordList[i][0];
            top10[i][1] = wordList[i][1];
        }
        return top10;
    }

    public static char[][] ascendingOrder(char[][] list) {
        for (int row = 0; row < list.length; row++) {
            for (int j = row + 1; j < list.length; j++) {
                int value1 = (int) list[row][1];
                int value2 = (int) list[j][1];

                if (value1 > value2) {
                    char temp = list[row][0];
                    list[row][0] = list[j][0];
                    list[j][0] = temp;

                    temp = list[row][1];
                    list[row][1] = list[j][1];
                    list[j][1] = temp;
                }

            }
        }
        return list;
    }

    public static char[][] getBottom5(char[][] wordList) {
        wordList = ascendingOrder(wordList);
        char bottom5[][] = new char[5][2];
        for (int i = 0; i < 5; i++) {
            bottom5[i][0] = wordList[i][0];
            bottom5[i][1] = wordList[i][1];
        }
        return bottom5;
    }

    public static char[][] getBottom10(char[][] wordList) {
        wordList = ascendingOrder(wordList);
        char bottom10[][] = new char[10][2];
        for (int i = 0; i < 10; i++) {
            bottom10[i][0] = wordList[i][0];
            bottom10[i][1] = wordList[i][1];
        }
        return bottom10;
    }

    public static char[][] descendingOrderChar(char[][] list) {
        for (int row = 0; row < list.length; row++) {
            for (int j = row + 1; j < list.length; j++) {
                int value1 = (int) list[row][1];
                int value2 = (int) list[j][1];

                if (value1 < value2) {
                    char temp = list[row][0];
                    list[row][0] = list[j][0];
                    list[j][0] = temp;

                    temp = list[row][1];
                    list[row][1] = list[j][1];
                    list[j][1] = temp;
                }

            }
        }
        return list;
    }

    public static char[][] getTop5Char(char[][] charList) {
        char top5[][] = new char[5][2];
        for (int i = 0; i < 5; i++) {
            top5[i][0] = charList[i][0];
            top5[i][1] = charList[i][1];
        }
        return top5;
    }

    public static char[][] getTop10Char(char[][] charList) {
        char top10[][] = new char[10][2];
        for (int i = 0; i < 10; i++) {
            top10[i][0] = charList[i][0];
            top10[i][1] = charList[i][1];
        }
        return top10;
    }

    public static char[][] ascendingOrderChar(char[][] list) {
        for (int row = 0; row < list.length; row++) {
            for (int j = row + 1; j < list.length; j++) {
                int value1 = (int) list[row][1];
                int value2 = (int) list[j][1];

                if (value1 > value2) {
                    char temp = list[row][0];
                    list[row][0] = list[j][0];
                    list[j][0] = temp;

                    temp = list[row][1];
                    list[row][1] = list[j][1];
                    list[j][1] = temp;
                }

            }
        }
        return list;
    }

    public static char[][] getBottom5Char(char[][] charList) {
        charList = ascendingOrderChar(charList);
        char bottom5[][] = new char[5][2];
        for (int i = 0; i < 5; i++) {
            bottom5[i][0] = charList[i][0];
            bottom5[i][1] = charList[i][1];
        }
        return bottom5;
    }

    public static char[][] getBottom10Char(char[][] charList) {
        charList = ascendingOrderChar(charList);
        char bottom10[][] = new char[10][2];
        for (int i = 0; i < 10; i++) {
            bottom10[i][0] = charList[i][0];
            bottom10[i][1] = charList[i][1];
        }
        return bottom10;
    }
    
}
