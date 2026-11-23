package ch06.test.question16;

public class Printer {
	// println() 메소드는 매개값을 콘솔에 출력합니다. println() 메소드의 매개값으로는 
	// int, boolean, double, String 타입 값을 줄 수 있습니다. 다음 조건과 예제 코드를 보고
	// Printer 클래스에서 println() 메소드를 오버로딩하여 선언해 보세요.
	public static void println(int param) {
		System.out.println(param);
	}
	
	public static void println(boolean param) {
		System.out.println(param);
	}
	
	public static void println(double param) {
		System.out.println(param);
	}
	
	public static void println(String param) {
		System.out.println(param);
	}
	
	// 16번 문제에서는 Printer 객체를 생성하고 println() 메소드를 호출했습니다.
	// 이번에는 Printer 객체를 생성하지 않고도 다음과 같이 호출할 수 있도록 Printer 클래스를 수정해보세요.
	
}
