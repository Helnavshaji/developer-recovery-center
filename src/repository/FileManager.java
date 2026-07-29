package repository;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    public void saveToFile(String fileName, ArrayList<String> data) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            for (String line : data) {
                writer.write(line);
                writer.newLine();
            }

            System.out.println("Data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error while saving file.");
        }
    }

    public ArrayList<String> loadFromFile(String fileName) {

        ArrayList<String> data = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {
                data.add(line);
            }

        } catch (IOException e) {
            System.out.println("File not found.");
        }

        return data;
    }
}
