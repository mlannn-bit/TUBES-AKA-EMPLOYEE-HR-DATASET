package sorting;

import model.Employee;
import java.util.List;
import java.util.ArrayList;

public class MergeSort implements SortingStrategy {

    private long comparisonCount = 0;

    @Override
    public void sort(List<Employee> employees, boolean ascending) {
        comparisonCount = 0;
        mergeSort(employees, 0, employees.size() - 1, ascending);
    }

    private void mergeSort(List<Employee> employees,int left,int right,boolean ascending) {

        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(employees, left, mid, ascending);
            mergeSort(employees, mid + 1, right, ascending);

            merge(employees, left, mid, right, ascending);
        }
    }

    private void merge(List<Employee> employees,int left,int mid,int right,boolean ascending) {

        List<Employee> temp = new ArrayList<>();

        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {

            comparisonCount++;

            int comparison = employees.get(i).getStartDate().compareTo(employees.get(j).getStartDate());

            boolean takeLeft = ascending ? comparison <= 0 : comparison >= 0;

            if (takeLeft) {
                temp.add(employees.get(i));
                i++;
            } else {
                temp.add(employees.get(j));
                j++;
            }
        }

        while (i <= mid) {
            temp.add(employees.get(i));
            i++;
        }

        while (j <= right) {
            temp.add(employees.get(j));
            j++;
        }

        for (int k = 0; k < temp.size(); k++) {
            employees.set(left + k, temp.get(k));
        }
    }

    @Override
    public String getName() {
        return "Merge Sort";
    }

    @Override
    public long getComparisonCount() {
        return comparisonCount;
    }
}
