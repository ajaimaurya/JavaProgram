import java.io.*;
public class ReadAndWrite {
    public static void main(String[] args) throws IOException 
    {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Enter your file name:");
        String fileName = br.readLine();
        FileOutputStream fos = new FileOutputStream(fileName);
        System.out.println("Enter data to write into the file (type 'exit' to finish");
        String line;
        while (!(line = br.readLine()).equals("exit")) {
            fos.write(line.getBytes());
            fos.write("\n".getBytes());
        }
        
    }
    
    
}            
