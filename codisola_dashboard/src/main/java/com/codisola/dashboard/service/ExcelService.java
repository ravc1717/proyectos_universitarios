package com.codisola.dashboard.service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;

@Service
public class ExcelService {

    public List<List<String>> leerExcel(InputStream inputStream) {

        List<List<String>> datos = new ArrayList<>();

        try {

            Workbook workbook = WorkbookFactory.create(inputStream);

            Sheet sheet = workbook.getSheetAt(0);

            DataFormatter formatter = new DataFormatter();

            for (Row row : sheet) {

                List<String> fila = new ArrayList<>();

                for (Cell cell : row) {

                    fila.add(
                            formatter.formatCellValue(cell)
                    );
                }

                datos.add(fila);
            }

            workbook.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return datos;
    }
}