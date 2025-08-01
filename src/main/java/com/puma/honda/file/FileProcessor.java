package com.puma.honda.file;
import com.puma.honda.model.Puma;
import com.puma.honda.model.Honda;
import java.io.*;
import java.util.*;

public class FileProcessor {
    public static List<Puma> readPumaFile(File file) {
        List<Puma> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] tokens = line.split("\\|");
                if (tokens.length >= 5)
                    list.add(new Puma(tokens[0], tokens[1], tokens[2], tokens[3], tokens[4]));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public static List<Honda> readHondaFile(File file) {
        List<Honda> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] tokens = line.split("\\|");
                if (tokens.length >= 6)
                    list.add(new Honda(tokens[0], tokens[1], Double.parseDouble(tokens[2]),
                        tokens[3], Integer.parseInt(tokens[4]), tokens[5]));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}