
package com.mycompany.wordcountanalyzer;
import java.io.FileNotFoundException;
import java.util.*;

public class DataCleaning {
    public static String RemoveSymbols(String InputString){
        return InputString.replaceAll("[^a-zA-Z0-9]", " ").replaceAll("\\s+", " ");
        
    }
    public static String RemoveStopWords(String InputString,String filePath) throws FileNotFoundException{
        ArrayList<String>list=Fileoperations.getStopWords(filePath);
        ArrayList<String> InputList=new ArrayList<String>();
           String inputArray[]=InputString.split(" ");
           for (String string : inputArray) {
           InputList.add(string);
        }
          InputList.removeAll(list);
          InputString =" ";
          for (String string : InputList) {
            InputString=InputString+string+" ";
            
        }return InputString;        
        
    }
    
}
