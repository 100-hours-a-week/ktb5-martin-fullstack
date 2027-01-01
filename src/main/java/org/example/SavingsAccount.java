//일반 적금 게좌 (금리 3%로 고정)

package org.example;

public class SavingsAccount extends Account {
    private double interestRate = 0.03;   // 금리 3%

    SavingsAccount(String owner) {
        super(owner);
        this.type = "적금 계좌";
    }

    @Override
    int calculateInterest() {
        return (int) (getBalance() * interestRate);
    }
}