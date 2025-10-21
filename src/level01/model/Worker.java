package level01.model;

public class Worker implements SalaryCalculable {

    private final String name;
    private final String lastName;
    protected double hourlyRate;

    public Worker(String name, String lastName, double hourlyRate) {
        validateData(name, lastName, hourlyRate);
        this.name = name;
        this.lastName = lastName;
        this.hourlyRate = hourlyRate;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    private void validateData(String name, String lastName, double hourlyRate) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name required");
        }

        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name required");
        }

        if (hourlyRate <= 0) {
            throw new IllegalArgumentException("Hourly rate must be positive");
        }
    }

    @Override
    public double calculateSalary(int hoursWorked) {
        if (hoursWorked <= 0) {
            throw new IllegalArgumentException("Hours must be positive");
        }
        return hoursWorked * hourlyRate;
    }
}
