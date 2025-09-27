
// java program to read text file
import java.io.*;
public class FileRead {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String fileName = "D://Temp";
        String line = null;
        
        try{
        //Assum default encoding
        FileReader fileReader = new FileReader(fileName);
        //always wrap filewriter  in bufferwriter
        BufferedReader bufferReader = new BufferedReader(fileReader);
        while((line=bufferReader.readLine())!=null){
            System.out.println(line);
        }
       
        bufferReader.close();
        
    }catch(FileNotFoundException e){
        System.out.println("unable to open file");        
    }catch(IOException ex){
        System.out.println("error reading file");
    }
}
}