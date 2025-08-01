package com.puma.honda.excel;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.*;

public class ExcelWriter {
    public static <T> void writeToExcel(String filePath, List<T> data, Class<? extends Annotation> annotation) {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Data");
            if (data.isEmpty()) return;

            Row header = sheet.createRow(0);
            Field[] fields = data.get(0).getClass().getDeclaredFields();
            List<Field> annotatedFields = new ArrayList<>();
            int col = 0;

            for (Field field : fields) {
                if (field.isAnnotationPresent(annotation)) {
                    field.setAccessible(true);
                    annotatedFields.add(field);
                    String headerName = (String) annotation.getMethod("value").invoke(field.getAnnotation(annotation));
                    header.createCell(col++).setCellValue(headerName);
                }
            }

            int rowNum = 1;
            for (T obj : data) {
                Row row = sheet.createRow(rowNum++);
                col = 0;
                for (Field field : annotatedFields) {
                    Object value = field.get(obj);
                    row.createCell(col++).setCellValue(value.toString());
                }
            }

            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}