public class magazine extends libraryItem implements renewable {

    private int issueNumber;

    public magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title);
        this.issueNumber = issueNumber;
    }

    @Override
    public double calculateFine(int overdueDays) {
        return Math.min(overdueDays * 3.0, 30.0);
    }

    @Override
    public int getLoanPeriod() {
        return 7;
    }

    @Override
    public String getCategory() {
        return "Magazine";
    }

    @Override
    public boolean renewLoan() {
        return recordRenewal(1);
    }

    @Override
    public int getRenewalLimit() {
        return 1;
    }

    public int getIssueNumber() {
        return issueNumber;
    }
}
