package com.employeepayroll;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileService {

    public void downloadPayslip(PaySlip paySlip) {

        PaySlip copy = paySlip.clone();

        String fileName = copy.getEmployee().getEmployeeId() + "_"
                + LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"))
                + ".txt";

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write(copy.toString());

            System.out.println("Payslip downloaded successfully.");
            System.out.println("File Name : " + fileName);

        } catch (IOException e) {
            System.out.println("Download Failed.");
        }
    }
}