import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    FileWriter fr = new FileWriter("file1.txt");

    public Main() throws IOException {
        fr.write("Java programming is fun!!!");
    }


    public static void main(String[] args) throws Exception {

        FileReader fr = new FileReader("File1.txt");
        FileWriter fw = new FileWriter("file2.txt");
        int i;
        while((i=fr.read())!=-1){
            fw.write((char)i);
        }
        System.out.println("The data is copied .");
        fr.close();
        fw.close();
    }
}