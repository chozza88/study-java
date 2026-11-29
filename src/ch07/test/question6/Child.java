package ch07.test.question6;

// Parent 클래스를 상속해서 Child 클래스를 다음과 같이 작성 했는데, Child 생성자에서 
// 컴파일 에러가 발생했습니다. 그 이유와 해결 방법을 설명해 보세요.
public class Child extends Parent{
	public int studentNo;
	
	public Child(String name, int studentNo) { 
		// 문제점은 Parent에서 생성자를 생성했는데, 생성자를 Child 자식 객체에서 호출하지 않는다.
//		this.name = name;
		// 이를 해결하기 위해서는 부모 생성자를 호출하여야 한다.
		super(name);
		this.studentNo = studentNo;
	}
}
