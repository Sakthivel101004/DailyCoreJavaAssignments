package stringStringbufferStringbuilderdeadlock;

public class Class2 {
synchronized public void methodB(Class1 a) {
		System.out.println("thread B");
	}
public void method2() {
	System.out.println("mehtod 2");
}

}
