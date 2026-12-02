package multithread;

public class Three {
	
	synchronized void customer() {
		System.out.println("customer waithing for the food ");
		
		try {
			wait();
			System.out.println("customer recevied the food");
		} catch (InterruptedException e) {
			System.out.println(e.getMessage() );
		}
		
		
	}
	
	synchronized void chef() {
		System.out.println("chef start preparing the food ..........!");
		
		try {
			Thread.sleep(1000);
			System.out.println("chef is prepared the food");
			notify();
		} catch (InterruptedException e) {
			System.out.println(e.getMessage() );
		}
		
		
	}
	public static void main(String[] args) {
		
				Three t=new Three();
		Thread t1=new Thread(()->t.customer());
		Thread t2=new Thread(()->t.chef());
		
		t1.start();
		t2.start();
	}

}
