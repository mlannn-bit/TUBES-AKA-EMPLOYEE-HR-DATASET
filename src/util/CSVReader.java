package util;

import model.Employee;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class CSVReader {

    public static ArrayList<Employee> readEmployees(String filePath) {
        ArrayList<Employee> employees = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            br.readLine();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("d-MMM-yy", java.util.Locale.ENGLISH);

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);

                String empID = data[0].trim();
                String firstName = data[1].trim();
                String lastName = data[2].trim();
                LocalDate startDate = LocalDate.parse(data[3].trim(), formatter);
                String title = data[5].trim();

                Employee employee = new Employee(
                        empID, firstName, lastName, startDate, title
                );

                employees.add(employee);
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }

        return employees;
    }
}
