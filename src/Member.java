public class Member {
    private String name;
    private final int membershipId;
    private final membershipType membershipType;
    private double balanceOwed;
    private int itemsHeld;


    public Member(String name, int membershipId, membershipType membershipType) {
        this(name, membershipId, membershipType , 0.0 );
    }

    public Member(String name, int membershipId, membershipType membershipType, double balanceOwed) {

        this.name = name;
        this.membershipId = membershipId;
        this.membershipType = membershipType;
        this.balanceOwed = balanceOwed;
        this.itemsHeld = 0;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Membership ID: " + membershipId);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Balance Owed: " + balanceOwed + " EGP");
        System.out.println("Items Held: " + itemsHeld);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void receiveFine(double fine){
        if (fine <= 0 ){
            return;
        }
        balanceOwed += fine;
    }

    public boolean makePayment(double amount){
        if (amount <= 0 || amount > balanceOwed){
            return false;
        }
        balanceOwed -= amount ;
        return true;
    }

    public boolean canBorrow(){
        return itemsHeld < 3 && balanceOwed < 100.0 ;
    }

    public void recordBorrowing() {
        itemsHeld++;
    }

    public void recordReturn(){
        if (itemsHeld > 0){
            itemsHeld--;
        }
    }

    public String getName() {
        return name;
    }

    public int getItemsHeld() {
        return itemsHeld;
    }

    public double getBalanceOwed() {
        return balanceOwed;
    }

    public membershipType getMembershipType() {
        return membershipType;
    }

    public int getMembershipId() {
        return membershipId;
    }
}