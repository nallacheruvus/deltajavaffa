package co.sa.cls;

import java.util.Scanner;

import co.sa.inte.IFaceFunA;
import co.sa.inte.IFaceFunB;

@FunctionalInterface
interface HeySay{
	void sayHello();
}

@FunctionalInterface
interface HeySayItalian{
	void sayHelloIt();
}

@FunctionalInterface
interface HeySayRussian{
	void sayHelloRus(String name);
}

@FunctionalInterface
interface GiveMeIterCou{
	void prnItCou();
}

public class MyClsMainA {
	
	public static void myMeth() {
		System.out.println("KIpaso komostos habla espaniol");
	}
	
	public static void myMetha() {
		System.out.println("Komostos Buenos dias");
	}
	
	public void saHeRus(String a) {
		System.out.println("Batre Oostra Senor/Senorita: "+a);
	}
	
	public static void main(String[] args) {
		IFaceFunB facb=MyClsD::new;
		facb.methA();
	}

	private static void methFive() {
		GiveMeIterCou cou=MyClsC::new;//method reference
		cou.prnItCou();
	}

	private static void methFour() {
		MyClsB b=new MyClsB();
		IFaceFunA funab=b::retRevaa;
		System.out.println(funab.retRev("Batre Oostra Senor/Senorita: Dmitriv mendeleev"));
	}

	private static void methThree() {
		MyClsMainA mn=new MyClsMainA();
		HeySayRussian hRs=mn::saHeRus;
		hRs.sayHelloRus("Dmitriv mendeleev");
	}

	private static void methTwo() {
		IFaceFunA funa=MyClsA::revStra;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a string that needs to be reversed");
		String a=scan.nextLine();
		System.out.println(funa.retRev(a));
	}

	private static void methOne() {
		HeySay say=MyClsMainA::myMeth;//method reference
		say.sayHello();
		HeySayItalian sayIt=MyClsMainA::myMetha;//method reference
		sayIt.sayHelloIt();
	}

}
