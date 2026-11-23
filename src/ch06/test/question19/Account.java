package ch06.test.question19;

public class Account {
	// 은행 계좌 객체인 Account 객체는 잔고(balance) 필드를 가지고 있습니다.
	// balance 필드는 음수값이 될 수 없고, 최대 백만 원까지만 저장할 수 있습니다. 
	// 외부에서 balance 필드를 마음대로 변경하지 못하고, 0 <= balance <= 1,000,000
	// 범위의 값만 가질 수 있도록 Account 클래스를 작성해 보세요.
	// 1. Setter와 Getter를 이용
	// 2. 0과 1,000,000은 MIN_BALANCE와 MAX_BALANCE 상수를 선언해서 이용
	// 3. Setter의 매개값이 음수이거나 백만 원을 초과하면 현재 balance 값을 유지 
	
	private int balance;
	private static final int MIN_BALANCE = 0;
	private static final int MAX_BALANCE = 1_000_000;
	
	public int getBalance() {
		return this.balance;
	}
	
	public void setBalance(int balance) {
		if(MIN_BALANCE <= balance && balance <= MAX_BALANCE) {
			this.balance = balance;
		}		
	}
	
	
}
