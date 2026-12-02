package multithread;

public class One extends Thread {
	
	public void run() {
		System.out.println("go to order");
		
		try {
			System.out.println("order is processing...");
			Thread.sleep(2000);
			
			System.out.println("....order is again processing");
		} catch (InterruptedException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("order is being proccesed");
	}

	public static void main(String[] args) {
		One o=new One();
		o.start();

	}

}
