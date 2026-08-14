import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        library myLibrary = new library(100, 50);

        book book1 = new book(
                101,
                "Clean Code",
                "Robert C. Martin",
                464
        );

        book book2 = new book(
                102,
                "Java Programming",
                "Herbert Schildt",
                800
        );

        magazine magazine1 = new magazine(
                201,
                "Tech Monthly",
                15
        );

        DVD dvd1 = new DVD(
                301,
                "The Matrix",
                136
        );

        myLibrary.registerItem(book1);
        myLibrary.registerItem(book2);
        myLibrary.registerItem(magazine1);
        myLibrary.registerItem(dvd1);

        Member member1 = new Member(
                "Ahmed Ali",
                1001,
                membershipType.STUDENT
        );

        Member member2 = new Member(
                "Sara Mohamed",
                1002,
                membershipType.STAFF
        );

        Member member3 = new Member(
                "Omar Hassan",
                1003,
                membershipType.PUBLIC
        );
        myLibrary.registerMemeber(member1);
        myLibrary.registerMemeber(member2);
        myLibrary.registerMemeber(member3);

        int choice;

        do {

            System.out.println();
            System.out.println("*************** Bayt Al Hekma Library *************** ");
            System.out.println("1. View catalogue");
            System.out.println("2. Register member");
            System.out.println("3. Borrow item");
            System.out.println("4. Return item");
            System.out.println("5. Renew loan");
            System.out.println("6. Search item by ID");
            System.out.println("7. View items by status");
            System.out.println("8. Pay outstanding fines");
            System.out.println("9. View all members");
            System.out.println("10. Library report");
            System.out.println("11. Mark item as lost");
            System.out.println("0. Exit");
            System.out.println("_____________________________________________________");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println();
                    System.out.println("**** Catalogue ****");
                    if (myLibrary.getCatalogueCount() == 0) {
                        System.out.println("Catalogue is empty.");
                    } else {
                        myLibrary.listCatalogue();
                    }
                    break;

                case 2:

                    scanner.nextLine();
                    System.out.print("Enter member name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter membership ID: ");
                    int membershipId = scanner.nextInt();
                    System.out.println("Select membership type:");
                    System.out.println("1. STUDENT");
                    System.out.println("2. STAFF");
                    System.out.println("3. PUBLIC");
                    System.out.print("Enter choice: ");
                    int typeChoice = scanner.nextInt();
                    membershipType type;
                    if (typeChoice == 1) {
                        type = membershipType.STUDENT;
                    } else if (typeChoice == 2) {
                        type = membershipType.STAFF;
                    } else if (typeChoice == 3) {
                        type = membershipType.PUBLIC;
                    } else {
                        System.out.println("Invalid membership type.");
                        break;
                    }
                    Member newMember =
                            new Member(name, membershipId, type);
                    if (myLibrary.registerMemeber(newMember)) {
                        System.out.println("Member registered successfully.");
                    } else {
                        System.out.println("Failed to register member. " + "ID may already exist or register is full.");
                    }
                    break;

                case 3:

                    System.out.print("Enter item ID: ");
                    int borrowItemId = scanner.nextInt();
                    System.out.print("Enter membership ID: ");
                    int borrowMemberId = scanner.nextInt();
                    libraryItem itemToBorrow =
                            myLibrary.findItem(borrowItemId);

                    Member memberToBorrow =
                            myLibrary.findMember(borrowMemberId);

                    if (itemToBorrow == null) {
                        System.out.println("Item not found.");
                    } else if (memberToBorrow == null) {
                        System.out.println("Member not found.");
                    } else if (itemToBorrow.getStatus()
                            != itemStatus.AVAILABLE) {

                        System.out.println(
                                "Item cannot be borrowed. " +
                                        "Current status: "
                                        + itemToBorrow.getStatus()
                        );

                    } else if (memberToBorrow.getItemsHeld() >= 3) {

                        System.out.println(
                                "Member cannot borrow more than 3 items."
                        );

                    } else if (memberToBorrow.getBalanceOwed() > 100.0) {

                        System.out.println(
                                "Member cannot borrow because balance owed " +
                                        "is greater than 100 EGP."
                        );

                    } else if (myLibrary.borrowItem(
                            borrowItemId,
                            borrowMemberId)) {

                        System.out.println(
                                "Item borrowed successfully."
                        );

                    } else {

                        System.out.println(
                                "Borrow operation failed."
                        );
                    }

                    break;

                case 4:

                    System.out.print("Enter item ID: ");
                    int returnItemId = scanner.nextInt();

                    libraryItem itemToReturn =
                            myLibrary.findItem(returnItemId);

                    if (itemToReturn == null) {

                        System.out.println("Item not found.");

                    } else if (itemToReturn.getStatus()
                            != itemStatus.ON_LOAN) {

                        System.out.println(
                                "Item is not currently on loan."
                        );

                    } else {

                        System.out.print(
                                "Enter overdue days (0 if returned on time): "
                        );

                        int overdueDays = scanner.nextInt();

                        if (overdueDays < 0) {

                            System.out.println(
                                    "Overdue days cannot be negative."
                            );

                        } else {

                            int borrowerId =
                                    itemToReturn.getBorrowerMemberId();

                            Member borrower =
                                    myLibrary.findMember(borrowerId);

                            double baseFine =
                                    itemToReturn.calculateFine(overdueDays);

                            double waiverRate =
                                    borrower.getMembershipType()
                                            .getWaiverRate();

                            double waiverAmount =
                                    baseFine * waiverRate;

                            double finalFine =
                                    baseFine - waiverAmount;

                            System.out.println();
                            System.out.println("**** Fine Breakdown ****");
                            System.out.println(
                                    "Base Fine: "
                                            + baseFine + " EGP"
                            );
                            System.out.println(
                                    "Waiver Rate: "
                                            + (waiverRate * 100) + "%"
                            );
                            System.out.println(
                                    "Waiver Amount: "
                                            + waiverAmount + " EGP"
                            );
                            System.out.println(
                                    "Final Fine: "
                                            + finalFine + " EGP"
                            );

                            if (myLibrary.returnItem(
                                    returnItemId,
                                    overdueDays)) {

                                System.out.println(
                                        "Item returned successfully."
                                );

                            } else {

                                System.out.println(
                                        "Return operation failed."
                                );
                            }
                        }
                    }

                    break;

                case 5:

                    System.out.print("Enter item ID: ");
                    int renewItemId = scanner.nextInt();

                    libraryItem itemToRenew =
                            myLibrary.findItem(renewItemId);

                    if (itemToRenew == null) {

                        System.out.println("Item not found.");

                    } else if (!(itemToRenew instanceof renewable)) {

                        System.out.println(
                                "This item cannot be renewed."
                        );

                    } else {

                        renewable renewableItem =
                                (renewable) itemToRenew;

                        if (renewableItem.renewLoan()) {

                            System.out.println(
                                    "Loan renewed successfully."
                            );

                            System.out.println(
                                    "Renewals used: "
                                            + itemToRenew.getRenewalsUsed()
                                            + " / "
                                            + renewableItem.getRenewalLimit()
                            );

                        } else {

                            System.out.println(
                                    "Renewal failed. The item may not be " +
                                            "on loan or the renewal limit has been reached."
                            );
                        }
                    }

                    break;

                case 6:

                    System.out.print("Enter item ID: ");
                    int searchId = scanner.nextInt();

                    libraryItem searchedItem =
                            myLibrary.findItem(searchId);

                    if (searchedItem == null) {

                        System.out.println("Item not found.");

                    } else {

                        System.out.println();
                        System.out.println("===== Item Details =====");
                        searchedItem.displayInfo();
                    }

                    break;

                case 7:

                    System.out.println("Select status:");
                    System.out.println("1. AVAILABLE");
                    System.out.println("2. ON_LOAN");
                    System.out.println("3. LOST");

                    System.out.print("Enter choice: ");
                    int statusChoice = scanner.nextInt();

                    itemStatus selectedStatus;

                    if (statusChoice == 1) {

                        selectedStatus = itemStatus.AVAILABLE;

                    } else if (statusChoice == 2) {

                        selectedStatus = itemStatus.ON_LOAN;

                    } else if (statusChoice == 3) {

                        selectedStatus = itemStatus.LOST;

                    } else {

                        System.out.println("Invalid status.");
                        break;
                    }

                    System.out.println();
                    System.out.println(
                            " Items with status: "
                                    + selectedStatus
                    );

                    myLibrary.listByStatus(selectedStatus);

                    break;

                case 8:

                    System.out.print("Enter membership ID: ");
                    int paymentMemberId = scanner.nextInt();

                    Member paymentMember =
                            myLibrary.findMember(paymentMemberId);

                    if (paymentMember == null) {

                        System.out.println("Member not found.");

                    } else {

                        System.out.println(
                                "Current balance: "
                                        + paymentMember.getBalanceOwed()
                                        + " EGP"
                        );

                        System.out.print("Enter payment amount: ");
                        double payment = scanner.nextDouble();

                        if (payment <= 0) {

                            System.out.println(
                                    "Payment must be positive."
                            );

                        } else if (payment >
                                paymentMember.getBalanceOwed()) {

                            System.out.println(
                                    "Payment cannot be greater than " +
                                            "the balance owed."
                            );

                        } else if (paymentMember.makePayment(payment)) {

                            System.out.println(
                                    "Payment successful."
                            );

                            System.out.println(
                                    "Remaining balance: "
                                            + paymentMember.getBalanceOwed()
                                            + " EGP"
                            );

                        } else {

                            System.out.println(
                                    "Payment failed."
                            );
                        }
                    }

                    break;
                case 9:

                    System.out.println();
                    System.out.println("**** All Members ****");

                    if (myLibrary.getMemberCount() == 0) {

                        System.out.println("No members registered.");

                    } else {

                        myLibrary.listMembers();
                    }

                    break;
                case 10:

                    myLibrary.displayReport();

                    break;
                case 11:

                    System.out.print("Enter item ID: ");
                    int lostItemId = scanner.nextInt();

                    libraryItem itemToLose =
                            myLibrary.findItem(lostItemId);

                    if (itemToLose == null) {

                        System.out.println("Item not found.");

                    } else if (itemToLose.getStatus()
                            == itemStatus.ON_LOAN) {

                        System.out.println(
                                "Cannot mark an item as LOST " +
                                        "while it is on loan."
                        );

                    } else if (itemToLose.getStatus()
                            == itemStatus.LOST) {

                        System.out.println(
                                "Item is already marked as LOST."
                        );

                    } else if (myLibrary.markItemAsLost(lostItemId)) {

                        System.out.println(
                                "Item marked as LOST successfully."
                        );

                    } else {

                        System.out.println(
                                "Could not mark item as LOST."
                        );
                    }

                    break;

                case 0:

                    System.out.println(
                            "Thank you for using Bayt Al Hekma Library."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice. Please try again."
                    );
            }

        } while (choice != 0);

        scanner.close();
    }
}