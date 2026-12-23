enum PolicyStatus{ DRAFT,ACTIVE,LAPSED,CANCELLED}
abstract class Policy{
    private String policyNumber;
    PolicyStatus status;
     Policy(String policyNumber,PolicyStatus status){
         if(policyNumber == null ||!policyNumber.matches("P\\d{3}")){
             throw new IllegalArgumentException("Invalid policy number");
         }
         this.policyNumber = policyNumber;
         this.status = status;
     }
     String  getPolicyNumber(){
         return policyNumber;
     }
     abstract double calculatePremium();

}
class MotorPolicy extends Policy{
    double vehicleValue;

    MotorPolicy(String number, PolicyStatus status, double vehicleValue) {
        super(number, status);
        this.vehicleValue = vehicleValue;
    }

    double calculatePremium() {
        return vehicleValue * 0.03;
    }
}
class HealthPolicy extends Policy {
    int age;

    HealthPolicy(String number, PolicyStatus status, int age) {
        super(number, status);
        this.age = age;
    }

    double calculatePremium() {
        return 5000 + age * 100;
    }
}
class TravelPolicy extends Policy {
    int days;

    TravelPolicy(String number, PolicyStatus status, int days) {
        super(number, status);
        this.days = days;
    }

    double calculatePremium() {
        return days * 150;
    }
}

public class P01 {
    public static void main(String[] args) {
        Policy[] policies = {
                new MotorPolicy("P001", PolicyStatus.ACTIVE, 500000),
                new HealthPolicy("P002", PolicyStatus.ACTIVE, 30),
                new TravelPolicy("P003", PolicyStatus.DRAFT, 10),
                new MotorPolicy("P004", PolicyStatus.LAPSED, 300000),
                new HealthPolicy("P005", PolicyStatus.CANCELLED, 45),
                new TravelPolicy("P006", PolicyStatus.ACTIVE, 5),
                new HomePolicy("P007", PolicyStatus.ACTIVE, 2000000),
                new HomePolicy("P008", PolicyStatus.DRAFT, 1500000)
        };

        for (Policy p : policies) {
            System.out.println(p.getPolicyNumber() + " " + p.status + " Premium: " + p.calculatePremium());
        }

        // 2D array: rows = regions (North, South), columns = months (Jan, Feb, Mar)
        double[][] monthly = {
                {10000, 12000, 11000},
                {15000, 14000, 16000}
        };

        System.out.println("\nRegion totals (monthly)");
        for (int i = 0; i < monthly.length; i++) {
            double total = 0;
            for (double amount : monthly[i]) {
                total += amount;
            }
            System.out.println("Region " + (i + 1) + ": " + total);
        }

        // Jagged array: each region has a different number of branches
        double[][] branches = {
                {5000, 6000},
                {7000, 8000, 9000},
                {4000}
        };

        System.out.println("\nRegion totals (branches)");
        double grandTotal = 0;
        for (int i = 0; i < branches.length; i++) {
            double total = 0;
            for (double amount : branches[i]) {
                total += amount;
            }
            grandTotal += total;
            System.out.println("Region " + (i + 1) + ": " + total);
        }
        System.out.println("Grand total: " + grandTotal);
    }
}
