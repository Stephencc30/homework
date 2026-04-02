package com.example.graded.exercise.two;

/* COPY THE Auditor CLASS FROM GRADED EXERCISE 1 */
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.Duration;


public class Auditor {

    // Complete this class based on the exercise instructions          
    private int frequencyRating;
    private int amountRating;
    private int locationRating;
    private int oddHoursRating;
    private int compositeRating;
    private int riskLevel;
    private String riskTitle;
    private String actionToTake;

    public int getFrequencyRating() {
        return frequencyRating;
    }

    public int getAmountRating() {
        return amountRating;
    }
    public int getLocationRating() {
        return locationRating;
    }

    public int getOddHourRating() {
        return oddHoursRating;
    }

    public int getCompositeRating() {
        return compositeRating;
    }

    public int getRiskLevel() {
        return riskLevel;
    }

    public String getRiskTitle() {
        return riskTitle;
    }

    public String getActionToTake() {
        return actionToTake;
    }

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private static final Scanner SCANNER = new Scanner(System.in);

    public void accountNumberInput() {
        System.out.println("===== Bank of Orion - All Accounts =====");
        for (AccountsEnum account : AccountsEnum.values()) {
            System.out.println(account);
            System.out.println("----------------------------------------");
        }

        String accountNumber = null;
        boolean isValid = false;
        while (!isValid) {
            System.out.print("Please enter the account number to investigate: ");
            accountNumber = SCANNER.nextLine().trim();
            for (AccountsEnum account : AccountsEnum.values()) {
                if (account.getAccountNumber().equals(account)) {
                    isValid = true;
                    break;
                }
            }
            if (!isValid) {
                System.out.println("Account number does not exist! Please enter a correct one.");
            }
        }
        auditTransactions(accountNumber);
    }

    public AuditResults auditTransactions(String accountNumber) {
        frequencyRating = 0;
        amountRating = 0;
        locationRating = 0;
        oddHoursRating = 0;
        compositeRating = 0;

        evaluateFrequency(accountNumber);
        evaluateAmount(accountNumber);
        evaluateLocation(accountNumber);
        evaluateOddHour(accountNumber);

        compositeRating = frequencyRating + amountRating + locationRating + oddHoursRating;
        evaluateRiskLevel(compositeRating);
        return null;
    }

    private void evaluateFrequency(String accountNumber) {
        List<LocalDateTime> transactionTimes = new ArrayList<>();
        for (TransactionsEnum trans : TransactionsEnum.values()) {
            if (trans.getAccountNumber().equals(accountNumber)) {
                LocalDateTime time = LocalDateTime.parse(trans.getTimestamp(), FORMATTER);
                transactionTimes.add(time);
            }
        }

        
        for (int i = 0; i < transactionTimes.size() - 1; i++) {
            LocalDateTime t1 = transactionTimes.get(i);
            LocalDateTime t2 = transactionTimes.get(i + 1);
            long minutes = Math.abs(Duration.between(t1, t2).toMinutes());

            if (minutes <= 1440) {
                frequencyRating += 5;
            } else if (minutes <= 2880) { 
                frequencyRating += 2;
            }
        }
    }

    private void evaluateAmount(String accountNumber) {
        for (TransactionsEnum trans : TransactionsEnum.values()) {
            if (trans.getAccountNumber().equals(accountNumber)) {
                double amount = trans.getAmount();
                if (amount > 5000) { 
                    amountRating += 5;
                } else if (amount > 100 && amount < 500) {
                    amountRating += 1;
                }
            }
        }
    }

    private void evaluateLocation(String accountNumber) {
        for (TransactionsEnum trans : TransactionsEnum.values()) {
            if (trans.getAccountNumber().equals(accountNumber)
                    && trans.getTransactionCategory().equals("International")) {
                locationRating += 5;
            }
        }
    }

    private void evaluateOddHour(String accountNumber) {
        for (TransactionsEnum trans : TransactionsEnum.values()) {
            if (trans.getAccountNumber().equals(accountNumber)) {
                LocalDateTime time = LocalDateTime.parse(trans.getTimestamp(), FORMATTER);
                int hour = time.getHour();
                if (hour < 6 || hour > 22) { 
                    oddHoursRating += 5;
                }
            }
        }
    }

    private void evaluateRiskLevel(int compositeRating) {
        RiskEnum risk;
        if (compositeRating < 40) {
            risk = RiskEnum.NO_RISK;
        } else if (compositeRating < 50) {
            risk = RiskEnum.NEGLIGIBLE_RISK;
        } else if (compositeRating < 60) {
            risk = RiskEnum.LOW_RISK;
        } else if (compositeRating < 70) {
            risk = RiskEnum.MEDIUM_RISK;
        } else if (compositeRating < 85) {
            risk = RiskEnum.HIGH_RISK;
        } else {
            risk = RiskEnum.CRITICAL;
        }

        this.riskLevel = risk.getRiskLeve();
        this.riskTitle = risk.getRiskTitle();
        this.actionToTake = risk.getActionToTake();
    }

    @Override
    public String toString() {
        return "===== Bank of Orion - Risk Audit Result =====\n" +
                "Transaction Frequency Risk: " + frequencyRating + "\n" +
                "Transaction Amount Risk: " + amountRating + "\n" +
                "Transaction Location Risk: " + locationRating + "\n" +
                "Transaction Timing Risk: " + oddHoursRating + "\n" +
                "Composite Risk: " + compositeRating + "\n" +
                "Estimated Risk Level: " + riskLevel + "\n" +
                "Overall Risk: " + riskTitle + "\n" +
                "Recommended Action: " + actionToTake + "\n" +
                "NOTE: Lower values are better.";
                    }
    } 