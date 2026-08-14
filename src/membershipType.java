public enum membershipType {
    STUDENT(0.25),
    STAFF(0.1),
    PUBLIC(0.0);

    private final double waiverRate;

    membershipType(double waiverRate) {
        this.waiverRate = waiverRate;
    }

    public double getWaiverRate() {
        return waiverRate;
    }
}
