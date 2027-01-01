//청년 적금 계좌 (적금 이자에 우대 금리 2% 추가)

package org.example;

public class YouthSavingsAccount extends SavingsAccount {
    private double bonusRate = 0.02;   // 우대 금리 2%

    YouthSavingsAccount(String owner) {
        super(owner);
        this.type = "청년 적금 계좌";
    }

    @Override
    int calculateInterest() {
        return super.calculateInterest() + (int) (getBalance() * bonusRate);
    }
}
