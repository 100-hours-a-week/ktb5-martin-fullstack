package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("이름을 입력하세요: ");
        String name = scanner.nextLine();

        // 계좌 3개를 미리 만들어 둠 (돌아와도 잔액이 유지되게 설정
        Account checking = new CheckingAccount(name);
        Account savings = new SavingsAccount(name);
        Account youth = new YouthSavingsAccount(name);

        // 계좌 선택
        while (true) {
            System.out.println();
            System.out.println("1.입출금 계좌  2.적금 계좌  3.청년 적금 계좌  0.종료");
            System.out.print("계좌 선택: ");
            int select = scanner.nextInt();

            Account account;
            if (select == 1) {
                account = checking;
            }
            else if (select == 2) {
                account = savings;
            }
            else if (select == 3) {
                account = youth;
            }
            else if (select == 0) {
                System.out.println("이용해 주셔서 감사합니다.");
                break;
            }
            else {
                System.out.println("메뉴에 있는 번호를 입력하세요.");
                continue;
            }

            // 선택한 계좌로 거래
            while (true) {
                System.out.println();
                System.out.println("1.입금  2.출금  3.조회  4.이자 받기  0.계좌 선택으로");
                System.out.print("메뉴 선택: ");
                int menu = scanner.nextInt();

                if (menu == 1) {
                    System.out.print("입금할 금액: ");
                    account.deposit(scanner.nextInt());
                }
                else if (menu == 2) {
                    if (account.getBalance() == 0) {
                        System.out.println("출금할 금액이 없습니다.");
                    }
                    else {
                        System.out.print("출금할 금액: ");
                        account.withdraw(scanner.nextInt());
                    }
                }
                else if (menu == 3) {
                    account.printInfo();
                }
                else if (menu == 4) {
                    int interest = account.calculateInterest();
                    if (interest == 0) {
                        System.out.println("받을 이자가 없습니다.");
                    }
                    else {
                        account.deposit(interest);
                    }
                }
                else if (menu == 0) {
                    break;
                }
                else {
                    System.out.println("메뉴에 있는 번호를 입력하세요.");
                }
            }
        }
        scanner.close();
    }
}