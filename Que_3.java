package Javatest3.io;

import java.io.*;

public class Que_3 {

    public void writeNote(String fileName, String note) {
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(note + System.lineSeparator());
            System.out.println("Note saved successfully.");
        } catch (IOException e) {
            System.out.println("File not saved: " + e.getMessage());
        }
    }
    public void createBackup(String sourceFile, String backupFile) {

        try (
                BufferedReader br = new BufferedReader(new FileReader(sourceFile));
                BufferedWriter bw = new BufferedWriter(new FileWriter(backupFile))
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }
            System.out.println("Backup created successfully.");

        } catch (IOException e) {
            System.out.println("Error: Could not create backup. " + e.getMessage());
        }
    }
    public static void main(String[] args) {

        Que_3 diary = new Que_3();

        diary.writeNote("my_diary.txt",
                "Entry 1: Today I started learning Java File I/O.");
        diary.writeNote("my_diary.txt",
                "Entry 2: It was a bit confusing, but I'm getting the hang of it.");
        diary.writeNote("my_diary.txt",
                "Entry 3: I successfully created and copied a file!");

        diary.createBackup("my_diary.txt", "diary_backup.txt");
    }
}
