
package service;

import benchmark.Benchmark;
import benchmark.DataScenarioGenerator;
import model.Employee;
import sorting.InsertionSort;
import sorting.MergeSort;
import sorting.SortingStrategy;

import java.util.ArrayList;
import java.util.List;

public class BenchmarkService {

    public static class TestResult {
        private final int dataSize;
        private final String scenario;
        private final String algorithm;
        private final double executionTime;
        private final long comparisons;

        public TestResult(int dataSize, String scenario,
                          String algorithm, double executionTime,
                          long comparisons) {
            this.dataSize = dataSize;
            this.scenario = scenario;
            this.algorithm = algorithm;
            this.executionTime = executionTime;
            this.comparisons = comparisons;
        }

        public int getDataSize() {
            return dataSize;
        }

        public String getScenario() {
            return scenario;
        }

        public String getAlgorithm() {
            return algorithm;
        }

        public double getExecutionTime() {
            return executionTime;
        }

        public long getComparisons() {
            return comparisons;
        }
    }

    public List<TestResult> runTests(
            List<Employee> employees,
            List<Integer> dataSizes,
            boolean ascending) {

        List<TestResult> results = new ArrayList<>();

        for (int size : dataSizes) {

            if (size < 1 || size > employees.size()) {
                throw new IllegalArgumentException(
                        "Ukuran data harus antara 1 sampai "
                                + employees.size()
                );
            }

            List<Employee> bestCase =
                    DataScenarioGenerator.generateBestCase(
                            employees, size, ascending);

            List<Employee> averageCase =
                    DataScenarioGenerator.generateAverageCase(
                            employees, size, ascending);

            List<Employee> worstCase =
                    DataScenarioGenerator.generateWorstCase(
                            employees, size, ascending);

            runScenario(results, bestCase, size, "Best Case", ascending);
            runScenario(results, averageCase, size, "Average Case", ascending);
            runScenario(results, worstCase, size, "Worst Case", ascending);
        }

        return results;
    }

    private void runScenario(
            List<TestResult> results,
            List<Employee> data,
            int size,
            String scenario,
            boolean ascending) {

        SortingStrategy[] algorithms = {
                new InsertionSort(),
                new MergeSort()
        };

        for (SortingStrategy algorithm : algorithms) {

            // Salinan agar setiap algoritma menerima data awal yang sama.
            List<Employee> testData = new ArrayList<>(data);

            Benchmark.Result result = Benchmark.runBenchmark(
                    algorithm,
                    testData,
                    ascending
            );

            results.add(new TestResult(
                    size,
                    scenario,
                    result.getAlgorithmName(),
                    result.getExecutionTime(),
                    result.getComparisons()
            ));
        }
    }
}
