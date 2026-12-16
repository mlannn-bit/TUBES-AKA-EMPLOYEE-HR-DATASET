
package sorting;

import model.Employee;
import java.util.List;

public class InsertionSort implements SortingStrategy {

    private long comparisonCount = 0;

    @Override
    public void sort(List<Employee> employees, boolean ascending) {

        comparisonCount = 0;

        for (int i = 1; i < employees.size(); i++) {
            Employee key = employees.get(i);
            int j = i - 1;

            while (j >= 0) {
                comparisonCount++;

                int comparison = employees.get(j).getStartDate()
                        .compareTo(key.getStartDate());

                boolean shouldShift = ascending
                        ? comparison > 0
                        : comparison < 0;

                if (!shouldShift) {
                    break;
                }

                employees.set(j + 1, employees.get(j));
                j--;
            }

            employees.set(j + 1, key);
        }
    }

    @Override
    public String getName() {
        return "Insertion Sort";
    }

    @Override
    public long getComparisonCount() {
        return comparisonCount;
    }
}

