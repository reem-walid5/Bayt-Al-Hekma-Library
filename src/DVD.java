public class DVD extends libraryItem{

    private int runtime;

    public DVD(int catalogueId, String title, int runtime) {
        super(catalogueId, title);
        this.runtime = runtime;
    }

    @Override
    public double calculateFine(int overdueDays) {
        return overdueDays*15.0;
    }

    @Override
    public int getLoanPeriod() {
        return 3;
    }

    @Override
    public String getCategory() {
        return "DVD";
    }

    public int getRuntime() {
        return runtime;
    }
}
