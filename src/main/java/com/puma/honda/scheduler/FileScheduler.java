package com.puma.honda.scheduler;

import com.puma.honda.excel.ExcelWriter;
import com.puma.honda.file.FileProcessor;
import com.puma.honda.model.Puma;
import com.puma.honda.model.Honda;
import com.puma.honda.annotations.PumaColumn;
import com.puma.honda.annotations.HondaColumn;

import java.io.File;
import java.util.*;

public class FileScheduler extends TimerTask {
    private final String dirPath;

    public FileScheduler(String dirPath) {
        this.dirPath = dirPath;
    }

    @Override
    public void run() {
        File dir = new File(dirPath);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".txt"));
        if (files == null) return;

        List<Puma> pumaData = new ArrayList<>();
        List<Honda> hondaData = new ArrayList<>();

        for (File file : files) {
            if (file.getName().toLowerCase().contains("puma")) {
                pumaData.addAll(FileProcessor.readPumaFile(file));
            } else if (file.getName().toLowerCase().contains("honda")) {
                hondaData.addAll(FileProcessor.readHondaFile(file));
            }
        }

        if (!pumaData.isEmpty()) {
            ExcelWriter.writeToExcel("puma.xlsx", pumaData, PumaColumn.class);
        }
        if (!hondaData.isEmpty()) {
            ExcelWriter.writeToExcel("honda.xlsx", hondaData, HondaColumn.class);
        }
    }
}