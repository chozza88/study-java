package ch06.test.question20;

public class Account {
	private String accountNumber;
	private String accountHolder;
	private int balance;
	
	// 계좌 생성
	public Account(String accountNumber, String accountHolder, int balance) {
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
		System.out.println("결과: 계좌가 생성되었습니다.");
	}
	
	// 계좌 목록
	public String getAccountNumber() {
		return this.accountNumber;
	}
	
	public String getAccountHolder() {
		return this.accountHolder;
	}
	
	public int getBalance() {
		return this.balance;
	}
	
	// 예금
	public void deposit(String accountNumber, int amount) {
		if(this.accountNumber.equals(accountNumber)) {
			this.balance += amount;
		}
	}
	
	// 출금
	public void withdraw(String accountNumber, int amount) {
		if(this.accountNumber.equals(accountNumber)) {
			this.balance -= amount;
			System.out.println("결과: 출금이 성공되었습니다.");
		}
	}
}
