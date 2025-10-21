package level01.model;

public class OnsiteWorker extends Worker {

    private static double gasolineCost = 18.0;

    public OnsiteWorker(String name, String lastName, double hourlyRate) {
        super(name, lastName, hourlyRate);
    }

    @Override
    public double calculateSalary(int hoursWorked) {
        return super.calculateSalary(hoursWorked) + gasolineCost;
    }

    public static void setGasolineCost(double newGasolineCost) {
        gasolineCost = newGasolineCost;
    }

    @Deprecated
    public void showTransportInfo() {
        System.out.println(getName() + " " + getLastName() + " works onsite at company facilities.");
        System.out.println("Fuel support applied (deprecated method): $" + gasolineCost);
    }
}
