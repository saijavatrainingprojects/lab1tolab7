package lab5;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.slf4j.*;

import java.io.*;
import java.nio.file.*;

public class PayrollProcessor {
    private static final Logger logger = LoggerFactory.getLogger(PayrollProcessor.class);

    public static void main(String[] args) {
        Path inputFile =  Paths.get("D:\\Java training labs\\TrainingLab\\src\\lab5\\employees.txt");
        Path outputFile = Paths.get("D:\\Java training labs\\TrainingLab\\src\\lab5\\processed_employees.txt");

        try (BufferedReader reader = Files.newBufferedReader(inputFile);
             BufferedWriter writer = Files.newBufferedWriter(outputFile, StandardOpenOption.CREATE)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                try {
                    String[] fields = line.split(",");
                    if (fields.length != 4) {
                        throw new InvalidEmployeeRecordException(lineNumber, "Incorrect number of fields");
                    }

                    String employeeIdStr = fields[0].trim();
                    String name = fields[1].trim();
                    String basicSalaryStr = fields[2].trim();
                    String bonusStr = fields[3].trim();

                    // Validate each field
                    int employeeId = parsePositiveInt(employeeIdStr, "EmployeeID", lineNumber);
                    if (name.isEmpty()) {
                        throw new InvalidEmployeeRecordException(lineNumber, "Name is empty");
                    }
                    double basicSalary = parsePositiveDouble(basicSalaryStr, "BasicSalary", lineNumber);
                    double bonus = parseDouble(bonusStr, "Bonus", lineNumber);

                    double netSalary = basicSalary + bonus;
                    String outputLine = String.format("%d,%s,%.2f,%.2f,%.2f", employeeId, name, basicSalary, bonus, netSalary);
                    writer.write(outputLine);
                    writer.newLine();

                    logger.info("Processed valid record at line {}", lineNumber);

                } catch (InvalidEmployeeRecordException e) {
                    logger.error("Invalid record: {}", e.getMessage());
                }
            }

        } catch (IOException e) {
           logger.error("I/O error: {}", e.getMessage(), e);
        }
    }

    private static int parsePositiveInt(String value, String fieldName, int lineNumber) throws InvalidEmployeeRecordException {
        try {
            int val = Integer.parseInt(value);
            if (val <= 0) throw new NumberFormatException();
            return val;
        } catch (NumberFormatException e) {
            throw new InvalidEmployeeRecordException(lineNumber, fieldName + " must be a positive integer");
        }
    }

    private static double parsePositiveDouble(String value, String fieldName, int lineNumber) throws InvalidEmployeeRecordException {
        try {
            double val = Double.parseDouble(value);
            if (val <= 0) throw new NumberFormatException();
            return val;
        } catch (NumberFormatException e) {
            throw new InvalidEmployeeRecordException(lineNumber, fieldName + " must be a positive number");
        }
    }

    private static double parseDouble(String value, String fieldName, int lineNumber) throws InvalidEmployeeRecordException {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            throw new InvalidEmployeeRecordException(lineNumber, fieldName + " must be a number");
        }
    }
}
