package co.sa.clsstr;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

import co.sa.dal.BaListCrea;
import co.sa.dal.BankAccount;

public class MnClsB {
	
	private static void prnRec(BankAccount b) {
		var str=String.format("Id:%d\nBank Name:%s\nAccount Name:%s\nBalance:%f₹\n",b.getBid(),b.getBname(),b.getAname(),b.getBal());
		System.out.println(str);
		System.out.println("*".repeat(40));
	}
	
	public static void main(String[] args) {
		BaListCrea dtList=new BaListCrea();
		List<BankAccount> li=dtList.retList();
		Stream<BankAccount> str=li.stream();
//		str.forEach((b)->{
//			System.out.println(b.toString());
//		});
		Consumer<BankAccount> cba=(a)->{
			System.out.println(a.toString());
		};
//		str.forEach(cba);
//		str.forEach(MnClsB::prnRec);
//		str.forEach(System.out::println);
	}
}
