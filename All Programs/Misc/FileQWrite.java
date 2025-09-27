// java program to write text file
import java.io.*;
public class FileQWrite {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String fileName = "D://Temp";
        
        try{
        //Assum default encoding
        FileWriter filewriter = new FileWriter(fileName);
        //always wrap filewriter  in bufferwriter
        BufferedWriter bufferwriter = new BufferedWriter(filewriter);
        bufferwriter.write("hello ");
        bufferwriter.write("this is one");
        bufferwriter.newLine();
        bufferwriter.write("testing");
        //close text file
        bufferwriter.close();
        
    }catch(IOException e){
        System.out.println("error writing to file " +fileName+" ");        
    }
}
}