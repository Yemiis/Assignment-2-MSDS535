/*
Name:
Declaration: By submitting this assignment to GitHub, you certify that:
“I affirm that this submission is my own work and that I have neither given nor received unauthorized assistance on this assignment.”
*/

import java.io.*;
import java.util.Scanner;

public class CopyFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the file name to be copied:");
        String sourceName = sc.nextLine().trim();

        System.out.println("Enter the file name to be pasted:");
        String targetName = sc.nextLine().trim();

        File sourceFile = new File(sourceName);
        File targetFile = new File(targetName);

        // 1) Copy file (read source -> write target)
        try (BufferedReader br = new BufferedReader(new FileReader(sourceFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(targetFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }

        } catch (FileNotFoundException e) {
            System.out.println("ERROR: Source file not found. Check file name/path.");
            System.out.println("Details: " + e.getMessage());
            return;
        } catch (IOException e) {
            System.out.println("ERROR: File read/write failed.");
            System.out.println("Details: " + e.getMessage());
            return;
        }

        // 2) Print the target file content
        try (BufferedReader br2 = new BufferedReader(new FileReader(targetFile))) {
            String line;
            while ((line = br2.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("ERROR: Could not read the target file after copying.");
            System.out.println("Details: " + e.getMessage());
            return;
        }

        // 3) Print metadata
        System.out.println();
        System.out.println("File name: " + targetFile.getName());
        System.out.println("Absolute path: " + targetFile.getAbsolutePath());
        System.out.println("Writeable: " + targetFile.canWrite());
        System.out.println("Readable " + targetFile.canRead());
        System.out.println("File size in bytes " + targetFile.length());
    }
}
