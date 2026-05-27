package co.sa.clsstr;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class MnClsA {
	
	private static void prnUp(String a) {
		System.out.println(a.toUpperCase());
	}
	
	public static void main(String[] args) {
		List<Long> lia=List.of(2l,3l,4l,5l,6l,7l,8l,9l,10l);
		lia.stream().forEach((a)->System.out.println(a));
		System.out.println("_".repeat(30));
		List lib=List.of(231, 222,333,444,555,666,777,888,99,100);
		lib.stream().forEach(System.out::println);
		System.out.println("_".repeat(30));
		List<String> lic=List.of("Engineering","Physics","Chemistry","Mathematics","Geology","Remote Sensing");
//		lic.stream().forEach(System.out::println);
		lic.stream().forEach(MnClsA::prnUp);
		
		
		
		
		
	}

	private static void sixthMeth() {
		Stream.of("Hanuman","Anjaneya","Anjani","Maruthi","Ramrakshak")
		.forEach(new Consumer<String>() {
			@Override
			public void accept(String t) {
				System.out.println(t.toUpperCase());
			}
		});
	}

	private static void fifthMeth() {
		Stream.of('a','e','i','o','u').forEach(new Consumer<Character>() {
			@Override
			public void accept(Character t) {
				System.out.println(t);
			}
		});
		System.out.println("_".repeat(30));
	}

	private static void fourthMeth() {
		List.of(true,true,true,false,false,false).stream().forEach(new Consumer<Boolean>() {
			@Override
			public void accept(Boolean t) {
				System.out.println(String.valueOf(t));
			}
		});
		System.out.println("*".repeat(40));
	}

	private static void thirdStream() {
		System.out.println("_".repeat(30));
		Stream<Double> strd=Stream.of(21.22222,43.44444,54.5555,65.6666,76.7777,87.888);
		strd.forEach(new Consumer<Double>() {
			@Override
			public void accept(Double t) {
				System.out.println(t);
			}
		});
		System.out.println("*".repeat(40));
	}

	private static void secStream() {
		System.out.println("_".repeat(30));
		var conc=new Consumer<Float>() {//3
			@Override
			public void accept(Float t) {
				System.out.println(t);
			}
		};
		Stream<Float> strc=Stream.of(21.22f,32.33f,54.555f,65.666f,76.777f,87.888f,98.999f);
		strc.forEach(conc);//terminal op
	}

	private static void firstStream() {
		Stream<Integer> stra = Stream.of(21, 22, 23, 24, 2526, 27, 28, 29, 30);
		List<Integer> li=List.of(21, 22, 23, 24, 2526, 27, 28, 29, 30);
		Stream<Integer> strb=li.stream();
		MyConsumerA consa=new MyConsumerA();//1
		stra.forEach(consa);
		System.out.println("*".repeat(40));
		Consumer<Integer> consb=new Consumer<Integer>() {//2
			@Override
			public void accept(Integer t) {
				System.out.println(t);
			}
		};
		strb.forEach(consb);
	}
}
