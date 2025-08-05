package generic;

class Apple{}

public class BoxEx {

	public static void main(String[] args) {
		Box<String> box = new Box<String>();
		box.set("홍길동");     
		String name = box.get();   
		System.out.println(name);
		
		Box<Apple> box2 = new Box<Apple>();
		box2.set(new Apple());   // 자동 타입 변환
		Apple apple = (Apple) box2.get();  // 강제 타입 변환

	}

}
