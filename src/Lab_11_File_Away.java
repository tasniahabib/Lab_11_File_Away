
import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Lab_11_File_Away {

    public static void main(String[] args) {

        JFileChooser fileChooser = new JFileChooser();

        int result = fileChooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {

            File selectedFile = fileChooser.getSelectedFile();

            int lineCount = 0;
            int wordCount = 0;
            int characterCount = 0;

            try (BufferedReader reader =
                         new BufferedReader(new FileReader(selectedFile))) {

                String line;

                while ((line = reader.readLine()) != null) {

                    lineCount++;

                    characterCount += line.length();

                    String trimmedLine = line.trim();

                    if (!trimmedLine.isEmpty()) {
                        String[] words = trimmedLine.split("\\s+");
                        wordCount += words.length;
                    }
                }

                System.out.println("===== FILE SUMMARY REPORT =====");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + characterCount);
                System.out.println("===============================");

            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }

        } else {
            System.out.println("No file was selected.");
        }
    }
}
