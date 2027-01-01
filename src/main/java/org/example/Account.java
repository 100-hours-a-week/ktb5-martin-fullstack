//계좌

package org.example;

public class Account {
    private String owner; //예금주
    private int balance; //잔액
    protected String type; //계좌 종류

    Account(String owner){
        this.owner = owner;
        this.balance = 0;
    }

    //잔액 읽기
    int getBalance() {
        return balance;
    }

    //입금하는 함수
    void deposit(int money){
        if (money <= 0) {
            System.out.println("0원보다 큰 금액을 입력하세요.");
        }
        else {
            balance = balance + money;
            System.out.println(money + "원 입금 완료! 잔액: " + balance + "원");
        }
    }

    //출금하는 함수
    void withdraw(int money){
        if (money <= 0){
            System.out.println("0원보다 큰 금액을 입력하세요.");
        }
        else if (money > balance){
            System.out.println("잔액이 부족합니다. 잔액: " + balance + "원");
        }
        else {
            balance = balance - money;
            System.out.println(money + "원 출금 완료! 잔액: " + balance + "원");
        }
    }
    //이자 계산하기 (기본 계좌는 이자가 없어서 0원으로 설정)
    int calculateInterest() {
        return 0;
    }

    //정보 보여주기
    void printInfo() {
        System.out.println("예금주: " + owner + ", 계좌 종류: " + type + ", 잔액: " + balance + "원");
    }
}
