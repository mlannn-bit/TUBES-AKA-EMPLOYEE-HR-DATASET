
package benchmark;

import model.Employee;
import sorting.SortingStrategy;

import java.util.List;

public class Benchmark {

    public static Result runBenchmark(SortingStrategy strategy,List<Employee> data,boolean ascending) {

        // Mulai pengukuran
        long startTime = System.nanoTime();

        // Jalankan algoritma sorting
        strategy.sort(data, ascending);

        // Akhiri pengukuran
        long endTime = System.nanoTime();

        // Hitung waktu dalam milidetik
        double executionTime =
                (endTime - startTime) / 1_000_000.0;

        // Ambil jumlah perbandingan
        long comparisons = strategy.getComparisonCount();

        return new Result(strategy.getName(),executionTime,comparisons
        );
    }

    // Menyimpan hasil pengujian
    public static class Result {

        private String algorithmName;
        private double executionTime;
        private long comparisons;

        public Result(String algorithmName,double executionTime,long comparisons) {

            this.algorithmName = algorithmName;
            this.executionTime = executionTime;
            this.comparisons = comparisons;
        }

        public String getAlgorithmName() {
            return algorithmName;
        }

        public double getExecutionTime() {
            return executionTime;
        }

        public long getComparisons() {
            return comparisons;
        }
    }
}
