//입출금 게좌

package org.example;

public class CheckingAccount extends Account {
    private int limit = 1000000;   // 1회 출금 한도 설정

    CheckingAccount(String owner) {
        super(owner);
        this.type = "입출금 계좌";
    }

    @Override
    void withdraw(int money) {
        if (money > limit) {
            System.out.println("한 번에 " + limit + "원까지만 출금할 수 있습니다.");
        } else {
            super.withdraw(money);
        }
    }
}