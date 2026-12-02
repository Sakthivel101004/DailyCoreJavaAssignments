package multithread;

public class Five {
	synchronized void consumer1() {
	System.out.println("consumer1 waiting for the product");
	try {
		wait();
		System.out.println("consumer1 is recevied the product");
	} catch (InterruptedException e) {
		
		e.printStackTrace();
	}
	}
	synchronized void consumer2() {
		System.out.println("consumer2 waiting for the product");
		try {
			wait();
			System.out.println("consumer2 is recevied the product");
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		}
	synchronized void consumer3() {
		System.out.println("consumer3 waiting for the product");
		try {
			wait();
			System.out.println("consumer3 is recevied the product");
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		}
	synchronized void product() {
		System.out.println("product is on the proccess ");
		try {
			Thread.sleep(2000);
			System.out.println("product1 is ready");
			notify();
			Thread.sleep(3000);
			System.out.println("All the products are ready");
			notifyAll();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		}

	public static void main(String[] args) {
		
		Five f=new Five();
		Thread t1=new Thread(()->f.consumer1());
		Thread t2=new Thread(()->f.consumer2());
		Thread t3=new Thread(()->f.consumer3());
		Thread t4=new Thread(()->f.product());
		t1.start();
		t2.start();
		t3.start();
		
		t4.start();
	}

}
