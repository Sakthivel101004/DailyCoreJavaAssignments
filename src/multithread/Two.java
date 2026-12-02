package multithread;

public class Two {
      int bal=5_000;
	synchronized  void withdraw(int amt) {
		if(bal>=amt) {
			bal=bal-amt;
			System.out.println("balance is "+bal);
		}
		else {
			System.out.println("low balance");
		}
	}
	synchronized void withdraw1(int amt) {
		if(bal>=amt) {
			bal=bal-amt;
			System.out.println(bal);
			
		}
		else {
			System.out.println("low balance "+bal);
		}
	}
	
	
	public static void main(String[] args) {
		Two t=new Two();
		
		Thread t1=new Thread(()->t.withdraw(4_000));
		Thread t2=new Thread(()->t.withdraw1(4_000));
		
t1.start();
t2.start();
	}

}
