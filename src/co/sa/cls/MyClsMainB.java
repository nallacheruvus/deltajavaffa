package co.sa.cls;

public class MyClsMainB {

	public MyClsMainB() {
		for (int i = 1; i <101; i++) {
			System.out.println("^^^^^^Log("+i+")="+Math.log(i));
		}
	}
	
	public static void methFirst() {
		for (int i = 1; i <101; i++) {
			System.out.println("%%%%%Sqrt("+i+")="+Math.sqrt(i));
		}
	}
	
	public void methSec() {
		for (int i = 1; i <101; i++) {
			System.out.println("*****Pow("+i+",2)="+Math.pow(i,2));
		}
	}
	
	
	public static void main(String[] args) {
		Runnable r1=MyClsMainB::methFirst;//static
		Thread thra=new Thread(r1);
		thra.start();
		MyClsMainB b=new MyClsMainB();
		Runnable r2=b::methSec;//non static
		r2.run();
		Runnable r3=MyClsMainB::new;//constructor
		r3.run();
		int aa=10;
		int bb=21;
		int cc=31;
		System.out.println(Math.max(aa, Math.max(cc, bb)));
	}
}
