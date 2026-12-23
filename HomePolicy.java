class HomePolicy extends Policy {
    double houseValue;

    HomePolicy(String number, PolicyStatus status, double houseValue) {
        super(number, status);
        this.houseValue = houseValue;
    }

    double calculatePremium() {
        return houseValue * 0.002;
    }
}
