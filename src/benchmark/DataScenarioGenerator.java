package benchmark;

import model.Employee;
import sorting.MergeSort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class DataScenarioGenerator {

    // BEST CASE: data sudah terurut sesuai arah sorting
    public static ArrayList<Employee> generateBestCase(List<Employee> employees, int size, boolean ascending) {

        ArrayList<Employee> data = new ArrayList<>(employees.subList(0, size));

        new MergeSort().sort(data, ascending);

        return data;
    }

    // WORST CASE: data terurut berlawanan arah
    public static ArrayList<Employee> generateWorstCase(List<Employee> employees, int size, boolean ascending) {

        ArrayList<Employee> data = generateBestCase(employees, size, ascending);

        Collections.reverse(data);

        return data;
    }

    // AVERAGE CASE: data diacak
    public static ArrayList<Employee> generateAverageCase(List<Employee> employees, int size, boolean ascending) {

        ArrayList<Employee> data = generateBestCase(employees, size, ascending);

        Collections.shuffle(data, new Random(42));

        return data;
    }
}
