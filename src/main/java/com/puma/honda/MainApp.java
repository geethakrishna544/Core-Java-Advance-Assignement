package com.puma.honda;

import com.puma.honda.file.FileProcessor;
import com.puma.honda.model.Puma;
import com.puma.honda.model.Honda;
import com.puma.honda.scheduler.FileScheduler;
import com.puma.honda.search.FilterService;
import com.puma.honda.validation.Validator;
import com.puma.honda.validation.ValidatorFactory;

import java.io.File;
import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        Timer timer = new Timer();
        timer.schedule(new FileScheduler("data"), 0, 30000);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Choose search option: 1. COLOR and TYPE 2. COLOR 3. TYPE");
            String input = scanner.nextLine();
            if ("exit".equalsIgnoreCase(input)) break;
            int option = Integer.parseInt(input);

            String color = "", type = "";

            if (option == 1 || option == 2) {
                System.out.print("Enter color: ");
                color = scanner.nextLine();
                Validator colorValidator = ValidatorFactory.getValidator("color");
                if (!colorValidator.isValid(color)) {
                    System.out.println("Invalid color.");
                    continue;
                }
            }

            if (option == 1 || option == 3) {
                System.out.print("Enter type: ");
                type = scanner.nextLine();
                Validator typeValidator = ValidatorFactory.getValidator("type");
                if (!typeValidator.isValid(type)) {
                    System.out.println("Invalid type.");
                    continue;
                }
            }

            List<Puma> pumas = FileProcessor.readPumaFile(new File("data/puma.txt"));
            List<Honda> hondas = FileProcessor.readHondaFile(new File("data/honda.txt"));

            List<Object> result = FilterService.filter(pumas, hondas, option, color, type);
            System.out.println("Results:");
            result.forEach(System.out::println);
        }
        scanner.close();
    }
}