package stringStringbufferStringbuilderdeadlock;

public class Class1 {
	synchronized public void methodA(Class2 b) {
		System.out.println("thread A");
	}
public void method1() {
	System.out.println("method 1");
}
}
