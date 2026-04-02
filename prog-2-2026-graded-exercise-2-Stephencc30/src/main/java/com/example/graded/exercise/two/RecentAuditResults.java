package com.example.graded.exercise.two;

/* COMPLETE AS PER THE INSTRUCTIONS */
import java.util.ArrayList;
import java.util.LinkedList;

public class RecentAuditResults {
    public ArrayList<String> accountNumbersList;
    public LinkedList<AuditResults> auditResultsList;

    public RecentAuditResults() {
        accountNumbersList = new ArrayList<>();
        auditResultsList = new LinkedList<>();
    }

    public void generateRecentAuditResults() {
        accountNumbersList.clear();
        for (TransactionsEnum transaction : TransactionsEnum.values()) {
            String accNum = transaction.getAccountNumber();
            if (!accountNumbersList.contains(accNum)) {
                accountNumbersList.add(accNum);
            }
        }

        auditResultsList.clear();
        Auditor auditor = new Auditor();
        for (String accNum : accountNumbersList) {
            AuditResults auditResult = auditor.auditTransactions(accNum);
            auditResultsList.add(auditResult);
        }
    }

    // auditResultsList的GETTER
    public LinkedList<AuditResults> getAuditResultsList() {
        return auditResultsList;
    }
}