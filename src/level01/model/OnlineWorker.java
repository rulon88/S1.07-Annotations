package level01.model;

public class OnlineWorker extends Worker {

    private static final double INTERNET_FLAT_RATE = 28.0;

    public OnlineWorker(String name, String lastName, double hourlyRate) {
        super(name, lastName, hourlyRate);
    }

    @Override
    public double calculateSalary(int hoursWorked) {
        return super.calculateSalary(hoursWorked) + INTERNET_FLAT_RATE;
    }

    @Deprecated
    public void showInternetInfo() {
        System.out.println(getName() + " " + getLastName() + " works remotely from home.");
        System.out.println("Monthly internet flat rate applied: $" + INTERNET_FLAT_RATE);
    }
}
