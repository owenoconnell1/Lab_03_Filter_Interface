import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import static java.nio.file.StandardOpenOption.CREATE;
public class ShortLister {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec = "";
        ArrayList<String> lines = new ArrayList<>();
        try{
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION){
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();
                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));
                ShortWordFilter filter = new ShortWordFilter();
                int line = 0;
                while (reader.ready()){
                    rec = reader.readLine();
                    String[] words = rec.split("\\s+");
                    for (String word : words){
                        if(filter.accept(word)){
                            lines.add(word);
                        }
                    }
                    line++;

                }
                System.out.println(lines);
                reader.close();
                System.out.println("\n\nData file read!");
            }
            else{
                System.out.println("Failed to choose a file to process");
                System.out.println("Run the program again!");
                System.exit(0);
            }
        }
        catch (FileNotFoundException e){
            System.out.println("File not found!!!");
            e.printStackTrace();
        }
        catch (IOException e){
            e.printStackTrace();
        }

    }
}
