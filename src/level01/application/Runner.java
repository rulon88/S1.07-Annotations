package level01.application;

import level01.model.OnlineWorker;
import level01.model.OnsiteWorker;
import level01.model.SalaryCalculable;

public class Runner {

    @SuppressWarnings("deprecation")
    public void runLevel1Exercises() {

        System.out.println("--- Exercise 1: Salary Calculation and @Override ---");

        OnlineWorker onlineWorker = new OnlineWorker("Emiliano", "Rulon", 32.0);
        System.out.println("Online Worker Salary for " + onlineWorker.getName()
                + " " + onlineWorker.getLastName() + ": $" + onlineWorker.calculateSalary(160));

        OnsiteWorker onsiteWorker = new OnsiteWorker("Sofia", "Martinez", 20.0);
        System.out.println("Onsite Worker Salary for " + onsiteWorker.getName()
                + " " + onsiteWorker.getLastName() + ": $" + onsiteWorker.calculateSalary(160));

        System.out.println("\n--- Demonstrating static attribute change (gasoline) ---");
        OnsiteWorker.setGasolineCost(40.0);
        System.out.println("Updated Onsite Worker Salary for " + onsiteWorker.getName()
                + " " + onsiteWorker.getLastName() + ": $" + onsiteWorker.calculateSalary(160));

        System.out.println("\n--- Demonstrating SalaryCalculable interface usage ---");
        SalaryCalculable worker1 = new OnlineWorker("Lucas", "Fernandez", 30.0);
        SalaryCalculable worker2 = new OnsiteWorker("Clara", "Lopez", 22.0);
        System.out.println("Generic Online Worker Salary: $" + worker1.calculateSalary(150));
        System.out.println("Generic Onsite Worker Salary: $" + worker2.calculateSalary(170));

        System.out.println("\n--- Exercise 2: Deprecated Methods Demonstration ---");
        onlineWorker.showInternetInfo();
        onsiteWorker.showTransportInfo();

        System.out.println("\n--- End of Level 1 Demonstrations ---");
    }
}
