package model;

import java.time.LocalDate;

public class Employee {
    
    private String empID;
    private String firstName;
    private String lastName;
    private LocalDate startDate;
    private String title;

    public Employee(String empID, String firstName, String lastName, LocalDate startDate, String title) {
        this.empID = empID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.startDate = startDate;
        this.title = title;
    }

    public String getEmpID() {
        return empID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empID='" + empID + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", startDate=" + startDate +
                ", title='" + title + '\'' +
                '}';
    }
}
