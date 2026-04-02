package com.example.graded.exercise.two;

/* COMPLETE AS PER THE INSTRUCTIONS */
import java.util.LinkedList;
import java.util.Scanner;

public class AuditResultsReview {
    private LinkedList<AuditResults> auditResultsListForReview;
    private Scanner scanner;

    public AuditResultsReview() {
        auditResultsListForReview = new LinkedList<>();
        scanner = new Scanner(System.in);
    }

    public void reviewAuditResults() {
        int choice;
        do {
            System.out.println("\nChoose one of the following review activities:");
            System.out.println("1. Generate audit results for review");
            System.out.println("2. Display all the audit results");
            System.out.println("3. List accounts with a specific risk level");
            System.out.println("4. Modify an audit result");
            System.out.println("5. Delete an audit result");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number (1-6).");
                scanner.next();
                System.out.print("Re-enter your choice: ");
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    generateAuditResults();
                    break;
                case 2:
                    displayAllAuditResults(auditResultsListForReview);
                    break;
                case 3:
                    searchByRiskLevel(auditResultsListForReview);
                    break;
                case 4:
                    modifyAuditResult(auditResultsListForReview);
                    break;
                case 5:
                    deleteAuditResult(auditResultsListForReview);
                    break;
                case 6:
                    System.out.println("Exiting review process");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again");
            }
        } while (choice != 6);
        scanner.close();
    }

    private void generateAuditResults() {
        RecentAuditResults recentAudits = new RecentAuditResults();
        recentAudits.generateRecentAuditResults();
        auditResultsListForReview.clear();
        auditResultsListForReview.addAll(recentAudits.getAuditResultsList());
        System.out.println("Audit results generated successfully!");
    }

    private void displayAllAuditResults(LinkedList<AuditResults> auditList) {
        if (auditList.isEmpty()) {
            System.out.println("No audit results to display!");
            return;
        }
        for (AuditResults result : auditList) {
            System.out.println("\n" + result);
        }
    }

    private void searchByRiskLevel(LinkedList<AuditResults> auditList) {
        if (auditList.isEmpty()) {
            System.out.println("No audit results to search!");
            return;
        }

        System.out.print("Enter the risk level to search (0-5): ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number (0-5).");
            scanner.next();
            System.out.print("Re-enter risk level: ");
        }
        int targetLevel = scanner.nextInt();
        scanner.nextLine();

        boolean found = false;
        for (AuditResults result : auditList) {
            if (result.getRiskLevel() == targetLevel) {
                found = true;
                System.out.println("\nAccount Number: " + result.getAccountNumber());
                System.out.println("Risk Title: " + result.getRiskTitle());
                System.out.println("Action To Take: " + result.getActionToTake());
            }
        }
        if (!found) {
            System.out.println("No audit results found with the specified risk level.");
        }
    }

    private void modifyAuditResult(LinkedList<AuditResults> auditList) {
        if (auditList.isEmpty()) {
            System.out.println("No audit results to modify!");
            return;
        }
        System.out.println("Please note that you can modify only the risk level, risk title, and action to take for an audit result.");
        System.out.print("Enter the account number to modify: ");
        String targetAcc = scanner.nextLine().trim();

        AuditResults targetResult = null;
        for (AuditResults result : auditList) {
            if (result.getAccountNumber().equals(targetAcc)) {
                targetResult = result;
                break;
            }
        }

        if (targetResult == null) {
            System.out.println("Audit result with the account number (" + targetAcc + ") not found");
            return;
        }

        System.out.println("\nCurrent Risk Level: " + targetResult.getRiskLevel());
        System.out.print("Enter new risk level (0-5) | Press ENTER to skip: ");
        String newLevelStr = scanner.nextLine().trim();
        if (!newLevelStr.isEmpty()) {
            try {
                int newLevel = Integer.parseInt(newLevelStr);
                targetResult.setRiskLevel(newLevel);
                System.out.println("Risk Level updated successfully");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format! Risk Level not updated.");
            }
        }

        System.out.println("\nCurrent Risk Title: " + targetResult.getRiskTitle());
        System.out.print("Enter new risk title | Press ENTER to skip: ");
        String newTitle = scanner.nextLine().trim();
        if (!newTitle.isEmpty()) {
            targetResult.setRiskTitle(newTitle);
            System.out.println("Risk Title updated successfully");
        }

        System.out.println("\nCurrent Action To Take: " + targetResult.getActionToTake());
        System.out.print("Enter new action to take | Press ENTER to skip: ");
        String newAction = scanner.nextLine().trim();
        if (!newAction.isEmpty()){
            targetResult.setActionToTake(newAction);
            System.out.println("Action to Take updated successfully");
        }
    }

    private void deleteAuditResult(LinkedList<AuditResults> auditList){
        if (auditList.isEmpty()) {
            System.out.println("No audit results to delete!");
            return;
        }
        System.out.print("Enter the account number to delete: ");
        String targetAcc = scanner.nextLine().trim();

        boolean deleted = false;
        for (int i = 0; i < auditList.size(); i++) {
            AuditResults result = auditList.get(i);
            if (result.getAccountNumber().equals(targetAcc)){
                auditList.remove(i);
                deleted = true;
                System.out.println("Audit result for the account number (" + targetAcc + ") deleted successfully");
                break;
            }
        }
        if (!deleted) {
            System.out.println("Audit result with the account number (" + targetAcc + ") not found");
        }
    }
}
