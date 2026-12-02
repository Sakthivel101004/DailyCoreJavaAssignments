package multithread;

public class Four {
	
	synchronized void  exam(String name) {
		System.out.println(name+" waiting the result");
		try {
			wait();
			System.out.println(name+" received the result");
		} catch (InterruptedException e) {
			
		}
		
	}
	synchronized void  exam1(String name) {
		System.out.println(name+" waiting the result");
		try {
			wait();
			System.out.println(name+" received the result");
		} catch (InterruptedException e) {
			
		}
		
	}
	synchronized void  exam2(String name) {
		System.out.println(name+" waiting the result");
		try {
			wait();
			System.out.println(name+" received the result");
		} catch (InterruptedException e) {
			
		}
		
	}
synchronized void  teacher() {
		System.out.println("teacher preparing  the result ......!");
		
		try {
			Thread.sleep(3500);
			System.out.println("teacher published the result");
			notifyAll();
		} catch (InterruptedException e) {
			
		}
	}
	
public static void  main(String args[]) {
	Four f=new Four();
	Thread t1=new Thread(()->f.exam("student 1"));
	Thread t2=new Thread(()->f.exam1("student 2"));
	Thread t3=new Thread(()->f.exam2("student 3"));
	Thread t4=new Thread(()->f.teacher());
	t1.start();
	t2.start();
	t3.start();
	t4.start();

	

	
}
}
