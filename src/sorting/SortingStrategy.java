package sorting;

import model.Employee;
import java.util.List;

public interface SortingStrategy {
    void sort(List<Employee> employees, boolean ascending);
    String getName();
    long getComparisonCount();
}


