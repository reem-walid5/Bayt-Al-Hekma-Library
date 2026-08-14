public class library {
    private libraryItem[] catalogue;
    private Member[] members;

    private int catalogueCount;
    private int memberCount;

    public library(int catalogueCapacity, int memberCapacity) {
        catalogue = new libraryItem[catalogueCapacity];
        members = new Member[memberCapacity];

        catalogueCount = 0;
        memberCount = 0;
    }

    public boolean registerItem(libraryItem item){
        if (catalogueCount >= catalogue.length){
            return false;
        }
        if (findItem(item.getCatalogueId()) != null) {
            return false;
        }
        catalogue[catalogueCount] = item;
        catalogueCount++;
        return true;

    }

    public boolean registerMemeber(Member member){
        if (memberCount >= members.length){
            return false;
        }
        if(findMember(member.getMembershipId()) != null){
            return false;
        }
        members[memberCount] = member;
        memberCount++;
        return true;
    }

    public libraryItem findItem(int catalogueId) {

        for (int i = 0; i < catalogueCount; i++) {

            if (catalogue[i].getCatalogueId() == catalogueId) {
                return catalogue[i];
            }
        }

        return null;
    }

    public Member findMember(int membershipId) {

        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMembershipId() == membershipId) {
                return members[i];
            }
        }

        return null;
    }

    public void listCatalogue() {

        for (int i = 0; i < catalogueCount; i++) {
            catalogue[i].displayInfo();
            System.out.println("-------------------------");
        }
    }

    public void listByStatus(itemStatus status) {

        boolean found = false;

        for (int i = 0; i < catalogueCount; i++) {

            if (catalogue[i].getStatus() == status) {
                catalogue[i].displayInfo();
                System.out.println("-------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No items found with status: " + status);
        }
    }

    public void listMembers() {

        for (int i = 0; i < memberCount; i++) {
            members[i].displayInfo();
            System.out.println("-------------------------");
        }
    }

    public int getItemsOnLoan() {
        int count = 0 ;
        for (int i = 0 ; i < catalogueCount ; i++){
            if (catalogue[i].getStatus() == itemStatus.ON_LOAN){
                count++;
            }
        }
        return count;
    }

    public double getLoanRate(){
        if (catalogueCount == 0){
            return 0.0;
        }
        return ((getItemsOnLoan() * 100) / catalogueCount);
    }

    public double getTotalOutstanding(){
        double total = 0 ;
        for (int i = 0 ; i < memberCount ; i++){
            total += members[i].getBalanceOwed();
        }
        return total;
    }

    public double getProjectedFines(int overdueDays) {

        if (overdueDays < 0) {
            return 0.0;
        }

        double total = 0.0;

        for (int i = 0; i < catalogueCount; i++) {

            if (catalogue[i].getStatus() == itemStatus.ON_LOAN) {
                total += catalogue[i].calculateFine(overdueDays);
            }
        }

        return total;
    }

    public boolean borrowItem(int catalogueId, int membershipId) {

        libraryItem item = findItem(catalogueId);
        Member member = findMember(membershipId);

        if (item == null || member == null) {
            return false;
        }

        if (!member.canBorrow()) {
            return false;
        }

        if (!item.lend(membershipId)) {
            return false;
        }

        member.recordBorrowing();

        return true;
    }

    public boolean returnItem(int catalogueId, int overdueDays) {
        libraryItem item = findItem(catalogueId);
        if (item == null) {
            return false;
        }
        if (item.getStatus() != itemStatus.ON_LOAN) {
            return false;
        }
        int memberId = item.getBorrowerMemberId();
        Member member = findMember(memberId);
        if (member == null) {
            return false;
        }
        double fine = item.calculateFine(overdueDays);
        fine = fine * (1 - member.getMembershipType().getWaiverRate());
        member.receiveFine(fine);
        item.returnItem();
        member.recordReturn();
        return true;
    }

    public boolean renewItem(int catalogueId) {

        libraryItem item = findItem(catalogueId);

        if (item == null) {
            return false;
        }

        if (!(item instanceof renewable)) {
            return false;
        }

        renewable renewableItem = (renewable) item;

        return renewableItem.renewLoan();
    }

    public boolean markItemAsLost(int catalogueId) {

        libraryItem item = findItem(catalogueId);

        if (item == null) {
            return false;
        }

        return item.markAsLost();
    }

    public void displayReport() {
        System.out.println("===== Library Report =====");
        System.out.println("Catalogue Size: " + catalogueCount);
        System.out.println("Total Items Ever Added: "+ libraryItem.getTotalItemsEverAdded());
        System.out.println("Items On Loan: "+ getItemsOnLoan());
        System.out.println("Loan Rate: " + getLoanRate() + "%");
        System.out.println("Total Outstanding: "+ getTotalOutstanding()+ " EGP");
        System.out.println("Projected Fines (5 days): "+ getProjectedFines(5)+ " EGP");
    }

    public int getCatalogueCount() {
        return catalogueCount;
    }

    public int getMemberCount() {
        return memberCount;
    }

    }
