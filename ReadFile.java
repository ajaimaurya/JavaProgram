import java.io.*;
public class ReadFile {
    public static void main(String[] args) throws IOException 
    {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Enter your file name to read:");
        String fileName = br.readLine();
        FileInputStream fis = new FileInputStream(fileName);
        int content;
        System.out.println("File content:");
        int vol=0,sp=0;
        while ((content = fis.read()) != -1) {
            if(content=='a' || content=='e' || content=='i' || content=='o' || content=='u' ||
               content=='A' || content=='E' || content=='I' || content=='O' || content=='U') {
                vol++;
            }
            else if(content==' ') {
                sp++;
            }
            
        }
        fis.close();
        System.out.println("Vowels: " + vol);
        System.out.println("Space: " + sp);
        
    }
}
