package benchmark;

import model.Employee;
import sorting.MergeSort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class DataScenarioGenerator {

    // Persentase "karyawan baru" yang ditambahkan ke data yang sudah terurut (best case)
    private static final double NEW_DATA_RATIO = 0.05;

    // Data terurut penuh sesuai arah sorting (dipakai average & worst case)
    private static ArrayList<Employee> sortedCopy(List<Employee> employees, int size, boolean ascending) {
        ArrayList<Employee> data = new ArrayList<>(employees.subList(0, size));
        new MergeSort().sort(data, ascending);
        return data;
    }

    // BEST CASE: data hampir terurut.
    // 95% data lama sudah terurut, lalu 5% karyawan baru ditambahkan di akhir
    // (mensimulasikan pembaruan inkremental pada laporan senioritas).
    public static ArrayList<Employee> generateBestCase(List<Employee> employees, int size, boolean ascending) {
        int newCount = Math.max(1, (int) (size * NEW_DATA_RATIO));
        ArrayList<Employee> data = sortedCopy(employees, size - newCount, ascending);
        data.addAll(employees.subList(size - newCount, size));
        return data;
    }

    // AVERAGE CASE: data diacak (seed tetap agar hasil bisa diulang)
    public static ArrayList<Employee> generateAverageCase(List<Employee> employees, int size, boolean ascending) {
        ArrayList<Employee> data = sortedCopy(employees, size, ascending);
        Collections.shuffle(data, new Random(42));
        return data;
    }

    // WORST CASE: data terurut berlawanan arah
    public static ArrayList<Employee> generateWorstCase(List<Employee> employees, int size, boolean ascending) {
        ArrayList<Employee> data = sortedCopy(employees, size, ascending);
        Collections.reverse(data);
        return data;
    }
}
