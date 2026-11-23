package ch06.test.question18;

public class ShopService {
	// 다음 예제 코드가 실행되면 "같은 ShopService 객체입니다."라는 메시지가 출력되도록,
	// 싱글톤 패턴을 사용해서 ShopService 클래스를 작성해 보세요.
	private static ShopService shopservice = new ShopService();
	
	private ShopService() {
		
	}
	
	public static ShopService getInstance() {
		return shopservice;
	}
}
