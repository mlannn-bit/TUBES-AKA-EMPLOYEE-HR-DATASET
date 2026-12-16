
import model.Employee;
import util.CSVReader;
import sorting.SortingStrategy;
import sorting.InsertionSort;
import sorting.MergeSort;
import benchmark.DataScenarioGenerator;
import benchmark.Benchmark;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final String LINE =
            "==============================================================";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Employee> employees =
                CSVReader.readEmployees("dataset/employee_data.csv");

        if (employees.isEmpty()) {
            System.out.println("Dataset kosong atau gagal dibaca!");
            scanner.close();
            return;
        }

        while (true) {

            System.out.println("\n");
            System.out.println(LINE);
            System.out.println("              EMPLOYEE SORTING BENCHMARK");
            System.out.println("              ANALISIS KOMPLEKSITAS ALGORITMA");
            System.out.println(LINE);
            System.out.println("  Dataset tersedia : " + employees.size() + " karyawan");
            System.out.println("  Algoritma        : Insertion Sort & Merge Sort");
            System.out.println("  Kriteria         : Start Date");
            System.out.println(LINE);

            System.out.println("  MENU UTAMA");
            System.out.println("  [1] Mulai Pengujian");
            System.out.println("  [2] Keluar");
            System.out.println(LINE);
            System.out.print("  Pilihan Anda: ");

            int choice = scanner.nextInt();

            if (choice == 2) {
                System.out.println("\n  Terima kasih telah menggunakan program!");
                break;
            }

            if (choice != 1) {
                System.out.println("\n  [!] Pilihan tidak valid.");
                continue;
            }

            System.out.print("\n  Masukkan jumlah data (1-" +
                    employees.size() + "): ");

            int inputSize = scanner.nextInt();

            if (inputSize <= 0 || inputSize > employees.size()) {
                System.out.println("  [!] Jumlah data tidak valid.");
                continue;
            }

            System.out.println("\n  ARAH PENGURUTAN");
            System.out.println("  [1] Ascending  (Tanggal lama -> baru)");
            System.out.println("  [2] Descending (Tanggal baru -> lama)");
            System.out.print("\n  Pilihan Anda: ");

            int orderChoice = scanner.nextInt();

            if (orderChoice != 1 && orderChoice != 2) {
                System.out.println("  [!] Pilihan arah tidak valid.");
                continue;
            }

            boolean ascending = (orderChoice == 1);

            System.out.println("\n\n" + LINE);
            System.out.println("                    PENGUJIAN DIMULAI");
            System.out.println(LINE);
            System.out.println("  Jumlah Data : " + inputSize);
            System.out.println("  Arah Sort   : " +
                    (ascending ? "Ascending" : "Descending"));
            System.out.println("  Total Tes   : 6 pengujian");
            System.out.println(LINE);

            ArrayList<Employee> bestCase =
                    DataScenarioGenerator.generateBestCase(
                            employees, inputSize, ascending);

            ArrayList<Employee> averageCase =
                    DataScenarioGenerator.generateAverageCase(
                            employees, inputSize, ascending);

            ArrayList<Employee> worstCase =
                    DataScenarioGenerator.generateWorstCase(
                            employees, inputSize, ascending);

            runScenario("BEST CASE",
                    "Data sudah terurut sesuai arah sorting",
                    bestCase, ascending);

            runScenario("AVERAGE CASE",
                    "Data dalam kondisi acak",
                    averageCase, ascending);

            runScenario("WORST CASE",
                    "Data terurut berlawanan arah sorting",
                    worstCase, ascending);

            System.out.println("\n\n" + LINE);
            System.out.println("                PENGUJIAN BERHASIL DISELESAIKAN");
            System.out.println(LINE);

            System.out.println("\n  Tekan [1] untuk pengujian baru.");
            System.out.println("  Tekan [2] untuk keluar.");
        }

        scanner.close();
    }

    private static void runScenario(
            String scenarioName,
            String description,
            List<Employee> scenarioData,
            boolean ascending) {

        System.out.println("\n\n");
        System.out.println(LINE);
        System.out.println("  SKENARIO: " + scenarioName);
        System.out.println("  " + description);
        System.out.println(LINE);

        System.out.println("\n  DATA SEBELUM SORTING");
        printEmployees(scenarioData);

        // Salinan data untuk masing-masing algoritma
        List<Employee> insertionData =
                new ArrayList<>(scenarioData);

        List<Employee> mergeData =
                new ArrayList<>(scenarioData);

        SortingStrategy insertionSort = new InsertionSort();
        SortingStrategy mergeSort = new MergeSort();

        // Benchmark Insertion Sort
        Benchmark.Result insertionResult =
                Benchmark.runBenchmark(
                        insertionSort, insertionData, ascending);

        // Benchmark Merge Sort
        Benchmark.Result mergeResult =
                Benchmark.runBenchmark(
                        mergeSort, mergeData, ascending);

        System.out.println("\n  DATA SETELAH SORTING (Insertion Sort)");
        printEmployees(insertionData);

        System.out.println("\n  HASIL PERBANDINGAN ALGORITMA");
        System.out.println("  ------------------------------------------------------------");

        System.out.printf("  %-18s | %-15s | %-15s%n",
                "Algoritma", "Waktu (ms)", "Perbandingan");

        System.out.println("  ------------------------------------------------------------");

        System.out.printf("  %-18s | %15.4f | %15d%n",
                insertionResult.getAlgorithmName(),
                insertionResult.getExecutionTime(),
                insertionResult.getComparisons());

        System.out.printf("  %-18s | %15.4f | %15d%n",
                mergeResult.getAlgorithmName(),
                mergeResult.getExecutionTime(),
                mergeResult.getComparisons());

        System.out.println("  ------------------------------------------------------------");

        String fasterAlgorithm =
                insertionResult.getExecutionTime()
                        <= mergeResult.getExecutionTime()
                        ? "Insertion Sort"
                        : "Merge Sort";

        System.out.println("\n  HASIL SEMENTARA");
        System.out.println("  Waktu tercepat: " + fasterAlgorithm);
        System.out.println("  Catatan: Hasil waktu dapat berubah antar pengujian.");
    }

    private static void printEmployees(List<Employee> employees) {

        int limit = Math.min(5, employees.size());

        System.out.println("  Menampilkan " + limit +
                " dari " + employees.size() + " data:");

        System.out.println("  ------------------------------------------------------------");

        for (int i = 0; i < limit; i++) {
            Employee employee = employees.get(i);

            System.out.printf("  %d. %-12s | %-22s | %s%n",
                    i + 1,
                    employee.getEmpID(),
                    employee.getFirstName() + " " + employee.getLastName(),
                    employee.getStartDate());
        }

        if (employees.size() > limit) {
            System.out.println("  ... " + (employees.size() - limit) +
                    " data lainnya tidak ditampilkan.");
        }

        System.out.println("  ------------------------------------------------------------");
    }
}
