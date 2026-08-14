public abstract class  libraryItem {
    private final int catalogueId;
    private final String title;
    private itemStatus status;
    private int borrowerMemberId;
    private int renewalsUsed;

    private static String libraryName = "Bayt Al Hekma Library";
    private static int totalItemsEverAdded = 0;

    public libraryItem(int catalogueId , String title) {
        this.title = title;
        this.catalogueId = catalogueId;
        this.status = itemStatus.AVAILABLE;
        this.borrowerMemberId = -1;
        this.renewalsUsed = 0;
        totalItemsEverAdded++;
    }

    public abstract double calculateFine(int overdueDays);

    public abstract int getLoanPeriod();

    public abstract String getCategory();

    public void displayInfo() {
        System.out.println("Catalogue ID: " + catalogueId);
        System.out.println("Category: " + getCategory());
        System.out.println("Title: " + title);
        System.out.println("Status: " + status);

        if (status == itemStatus.ON_LOAN) {
            System.out.println("Borrower Member ID: " + borrowerMemberId);
        } else {
            System.out.println("Borrower Member ID: None");
        }

        System.out.println("Loan Period: " + getLoanPeriod() + " days");
        System.out.println("One-day Fine: " + calculateFine(1) + " EGP");
    }

    public boolean lend(int memberId){
        if (status != itemStatus.AVAILABLE){
            return false;
        }
        status = itemStatus.ON_LOAN;
        borrowerMemberId = memberId;
        return true;
    }

    public void returnItem(){
        status = itemStatus.AVAILABLE;
        borrowerMemberId = -1;
        renewalsUsed = 0;
    }

    public boolean recordRenewal(int renewalLimit) {
        if (status != itemStatus.ON_LOAN) {
            return false;
        }
        if (renewalsUsed >= renewalLimit) {
            return false;
        }
        renewalsUsed++;
        return true;
    }


    public boolean markAsLost() {
        if (status != itemStatus.AVAILABLE) {
            return false;
        }

        status = itemStatus.LOST;
        return true;
    }

    public int getCatalogueId() {
        return catalogueId;
    }

    public String getTitle() {
        return title;
    }

    public itemStatus getStatus() {
        return status;
    }

    public int getRenewalsUsed() {
        return renewalsUsed;
    }

    public int getBorrowerMemberId() {
        return borrowerMemberId;
    }

    public static String getLibraryName() {
        return libraryName;
    }

    public static double getAdministrativeCharge() {
        double administrativeCharge = 10.0;
        return administrativeCharge;
    }

    public static int getTotalItemsEverAdded() {
        return totalItemsEverAdded;
    }
}
