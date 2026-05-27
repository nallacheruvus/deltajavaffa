package co.sa.dal;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class MnClsTesterReg {

	private static final BankTabJDBC bankTabJDBC = new BankTabJDBC();
	private static final List<Register> li= bankTabJDBC.retRegs();
	public static void main(String[] args) {
	}

	/**
	 * select * from register where name like 'k%';
	 */
	private static void fifthQuery() {
		Predicate<Register> predb=(a)->a.getName().startsWith("k");
		li.stream().filter(predb).forEach(System.out::println);
	}

	private static void fourthQuery() {
		Predicate<Register> predr=(a)->(a.getId()==1||a.getId()==3||a.getId()==5||a.getId()==7||a.getId()==9);
//		select * from register where id in (1,3,5,7,9);
		//		li.stream()
//		.filter(predr)
//		.forEach(System.out::println);
//		select * from register where id in (2,4,6,8,10);
//		 select * from register where id not in (1,3,5,7,9);
		li.stream().filter(predr.negate())
		.forEach(System.out::println);
	}

	/**
	 * select * from register limit 0,5;
	 */
	private static void thirdQuery() {
		li.stream().limit(5).forEach(System.out::println);
	}

	/**
	 * select * from register order by id desc
	 */
	private static void secQuery() {
		li.stream().sorted((a,b)->b.getId()-a.getId()).forEach(System.out::println);
	}

	private static void firstQuery() {
		Stream<Register> strReg=li.stream();
		Consumer<Register> cons=new Consumer<Register>() {
			@Override
			public void accept(Register t) {
				String fin=String.format("id:%d\nname:%s\nemail:%s\nmobile:%s\n", t.getId(),t.getName(),t.getEmail(),t.getMobile());
				System.out.println(fin);
			}
		};
		strReg.forEach(cons);
	}

}
