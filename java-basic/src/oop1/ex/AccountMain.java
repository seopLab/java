package oop1.ex;

public class AccountMain {
    public static void main(String[] args) {
        Account account = new Account();

        //계좌에 10000원을 입금해라
        account.deposit(10000);
        System.out.println("잔고: " + account.balance);
        //계좌에 9000원을 출금해라
        account.withdraw(9000);
        System.out.println("잔고: " + account.balance);
        //게좌에서 2000원 출금을 시도해라 -> '잔액부족' 출력
        account.withdraw(2000);
        //잔고를 출력핼가
        System.out.println("잔고: " + account.balance);
    }
}
