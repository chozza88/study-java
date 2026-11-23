package ch06.test.question20;

import java.util.Scanner;

public class BankApplication {
	public static void main(String[] args) {
		Account[] account = new Account[100];
		Scanner scanner = new Scanner(System.in);
		String select = "";
		int index = 0;
		while(true) {
			System.out.println("---------------------------------------------");
			System.out.println("1.계좌생성 | 2.계좌목록 | 3.예금 | 4.출금 | 5.종료");
			System.out.println("---------------------------------------------");
			System.out.print("선택>");
			select = scanner.nextLine();
			
			if(select.equals("1")) {
				String accountHolder = "";
				String accountName = " ";
				int balance = 0;
				System.out.println("--------");
				System.out.println("계좌생성");
				System.out.println("--------");
				System.out.print("계좌번호: ");
				accountHolder = scanner.nextLine();
				System.out.print("계좌주: ");
				accountName = scanner.nextLine();
				System.out.print("초기입금액: ");
				balance = Integer.parseInt(scanner.nextLine());
				account[index] = new Account(accountHolder, accountName, balance);
				index++;
			}else if(select.equals("2")) {
				System.out.println("--------");
				System.out.println("계좌목록");
				System.out.println("--------");
				for(int i = 0; i < index; i++) {
					System.out.printf("%s\t%s\t%d\n", account[i].getAccountHolder(), account[i].getAccountNumber(), account[i].getBalance());
				}
			}else if(select.equals("3")) {
				String accountHolder = "";
				int depositAmount;
				System.out.println("--------");
				System.out.println("예금");
				System.out.println("--------");
				System.out.print("계좌번호: ");
				accountHolder = scanner.nextLine();
				System.out.print("예금액: ");
				depositAmount = Integer.parseInt(scanner.nextLine());
				
				for(int i = 0; i < index; i++) {
					account[i].deposit(accountHolder, depositAmount);
				}
			}else if(select.equals("4")) {
				String accountHolder = "";
				int withdrawAmount;
				System.out.println("--------");
				System.out.println("출금");
				System.out.println("--------");
				System.out.print("계좌번호: ");
				accountHolder = scanner.nextLine();
				System.out.print("출금액: ");
				withdrawAmount = Integer.parseInt(scanner.nextLine());
				
				for(int i = 0; i < index; i++) {
					account[i].withdraw(accountHolder, withdrawAmount);
				}
			}else {
				System.out.println("프로그램 종료");
				break;
			}
			
		}
	}
	
}
