package OOPS.ExceptionHandling.ThrowAndThrows;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Demo2 {
    public static void readFile(String filename) throws IOException{
        FileReader file = new FileReader(filename);
        BufferedReader reader = new BufferedReader(file);
        System.out.println("File content: "+reader.readLine());
        reader.close();
    }
    public static void main(String[] args) {
        try{
            readFile("sample.txt");
        }
        catch(IOException e){
            System.out.println("Exception caught: "+e.getMessage());
        }
        finally{
            System.out.println("File reading is completed");
        }
    }
}
