public class book extends libraryItem implements renewable {

    private String Author;
    private int pagecount;

    public book(int catalogueId, String title, String author, int pagecount) {
        super(catalogueId, title);
        Author = author;
        this.pagecount = pagecount;
    }

    @Override
    public double calculateFine(int overdueDays) {
        return overdueDays * 5.0;
    }

    @Override
    public int getLoanPeriod() {
        return 14;
    }

    @Override
    public String getCategory() {
        return "Book";
    }

    @Override
    public boolean renewLoan() {
        return recordRenewal(2);
    }

    @Override
    public int getRenewalLimit() {
        return 2;
    }

    public String getAuthor() {
        return Author;
    }

    public int getPagecount() {
        return pagecount;
    }

    public void setAuthor(String author) {
        Author = author;
    }
}
