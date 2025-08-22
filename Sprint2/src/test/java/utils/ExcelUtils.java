package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    public static List<String> getInputDataInvoice(String filePath, String testCaseId) {
        List<String> inputData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();

            while (rows.hasNext()) {
                Row row = rows.next();
                Cell idCell = row.getCell(0);

                if (idCell != null && idCell.getStringCellValue().equalsIgnoreCase(testCaseId)) {
                    for (int i = 2; i < 10; i++) {
                        Cell cell = row.getCell(i);
                        inputData.add(getCellValueAsString(cell));
                    }
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return inputData;
    }

    public static List<String> getInputDataPurchase(String filePath, String testCaseId) {
        List<String> inputData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();

            while (rows.hasNext()) {
                Row row = rows.next();
                Cell idCell = row.getCell(0);

                if (idCell != null && idCell.getStringCellValue().equalsIgnoreCase(testCaseId)) {
                    for (int i = 2; i <= 11; i++) { 
                        Cell cell = row.getCell(i);
                        inputData.add(getCellValueAsString(cell));
                    }
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return inputData;
    }

    
    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
}
