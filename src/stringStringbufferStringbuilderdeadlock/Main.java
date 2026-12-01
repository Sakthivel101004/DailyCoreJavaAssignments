package stringStringbufferStringbuilderdeadlock;

public class Main {
	
	public  void one() {    //string
		String word="oNe of the";
		word=word.toLowerCase();
		System.out.println(word);
		int v=0;
		int c=0;
		int s=0;
		
		for(int i=0;i<word.length();i++) {
			char ch=word.charAt(i);
			if(ch==' ') {
				s++;
			}
			else if(ch=='a' || ch=='e' || ch=='i'|| ch=='o'|| ch=='u' ){
				v++;
			}
			else if(ch >'a' && ch<='z') {
				c++;
			}
			
		}
		System.out.println("no of vowels is "+v);
		System.out.println("no of space is "+ s);
		System.out.println("no of consonent is "+c);
	}
	
	public  void two() {
		//StringBuffer & StringBuilder
				String s1="sakthi";
				
				StringBuilder build= new StringBuilder(s1);
				build.reverse();
				System.out.println(build);
				
				
				StringBuffer buffer=new StringBuffer(s1);
				buffer.append("vel");
				System.out.println(buffer);
	}

	public static void main(String[] args) {
		
		Main m=new Main();
		m.one();
		m.two();
		
		Class1 one=new Class1();
		Class2 two=new Class2();
		Thread t1=new Thread(()->{
			one.methodA(two);
			one.method1();
		});
		Thread t2=new Thread(()->{
			two.methodB(one);
			two.method2();
		});
		
		t1.start();
		t2.start();
		
	}

}
