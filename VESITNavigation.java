import java.awt.Desktop;
import java.net.URI;
import java.util.Scanner;

// Node of Doubly Linked List
class PageNode {
    String pageName;
    String url;
    PageNode prev;
    PageNode next;

    PageNode(String pageName, String url) {
        this.pageName = pageName;
        this.url = url;
        this.prev = null;
        this.next = null;
    }
}

// Browser Navigation using Doubly Linked List
class VESITBrowser {

    PageNode head = null;
    PageNode current = null;

    // Open website in default browser
    void openWebsite(PageNode page) {
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(page.url));
                System.out.println("Opening: " + page.pageName);
            } else {
                System.out.println("Browser opening is not supported.");
                System.out.println("URL: " + page.url);
            }
        } catch (Exception e) {
            System.out.println("Unable to open website automatically.");
            System.out.println("Please open manually: " + page.url);
        }
    }

    // Visit a new website page
    void visitPage(String name, String url) {

        PageNode newNode = new PageNode(name, url);

        if (head == null) {
            head = newNode;
            current = newNode;
        } else {
            // Remove forward history
            current.next = null;

            newNode.prev = current;
            current.next = newNode;
            current = newNode;
        }

        openWebsite(current);
    }

    // Navigate to previous page
    void goBack() {

        if (current == null || current.prev == null) {
            System.out.println("No previous page available!");
            return;
        }

        current = current.prev;

        System.out.println("Navigating Back to: " + current.pageName);
        openWebsite(current);
    }

    // Navigate to next page
    void goForward() {

        if (current == null || current.next == null) {
            System.out.println("No forward page available!");
            return;
        }

        current = current.next;

        System.out.println("Navigating Forward to: " + current.pageName);
        openWebsite(current);
    }

    // Display current page
    void showCurrentPage() {

        if (current == null) {
            System.out.println("No page is currently open.");
        } else {
            System.out.println("Current Page: " + current.pageName);
            System.out.println("URL: " + current.url);
        }
    }

    // Display complete navigation history
    void displayHistory() {

        if (head == null) {
            System.out.println("Navigation history is empty!");
            return;
        }

        PageNode temp = head;

        System.out.println("\n===== VESIT NAVIGATION HISTORY =====");

        while (temp != null) {

            if (temp == current) {
                System.out.println(temp.pageName + " <-- CURRENT PAGE");
            } else {
                System.out.println(temp.pageName);
            }

            temp = temp.next;
        }
    }
}

// Main class
public class VESITNavigation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VESITBrowser browser = new VESITBrowser();

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println(" VESIT WEBSITE NAVIGATION SYSTEM");
            System.out.println("================================");

            System.out.println("1. Home");
            System.out.println("2. Computer Engineering");
            System.out.println("3. Admissions");
            System.out.println("4. Library");
            System.out.println("5. Student ICT Support");
            System.out.println("6. Placement");
            System.out.println("7. Amphitheater");
            System.out.println("8. Go Back");
            System.out.println("9. Go Forward");
            System.out.println("10. Show Current Page");
            System.out.println("11. Display Navigation History");
            System.out.println("12. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        browser.visitPage(
                            "VESIT Home",
                            "https://vesit.ves.ac.in/"
                        );
                        break;

                    case 2:
                        browser.visitPage(
                            "Computer Engineering",
                            "https://vesit.ves.ac.in/academics/undergraduate/computer-engineering/"
                        );
                        break;

                    case 3:
                        browser.visitPage(
                            "Admissions",
                            "https://vesit.ves.ac.in/admission/"
                        );
                        break;

                    case 4:
                        browser.visitPage(
                            "Library",
                            "https://vesit.ves.ac.in/infrastructure/library/"
                        );
                        break;

                    case 5:
                        browser.visitPage(
                            "Student ICT Support",
                            "https://vesit.ves.ac.in/students-corner/student-support/ict-support/g-suite-facility/"
                        );
                        break;

                    case 6:
                        browser.visitPage(
                            "Placement",
                            "https://vesit.ves.ac.in/placement/about-tpc/"
                        );
                        break;

                    case 7:
                        browser.visitPage(
                            "Amphitheater",
                            "https://vesit.ves.ac.in/infrastructure/amphitheater/"
                        );
                        break;

                    case 8:
                        browser.goBack();
                        break;

                    case 9:
                        browser.goForward();
                        break;

                    case 10:
                        browser.showCurrentPage();
                        break;

                    case 11:
                        browser.displayHistory();
                        break;

                    case 12:
                        System.out.println(
                            "Thank you for using VESIT Navigation System!"
                        );
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }

        } while (choice != 12);
    }
}
