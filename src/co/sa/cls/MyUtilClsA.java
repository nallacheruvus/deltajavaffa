package co.sa.cls;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class MyUtilClsA {
	public void secMeth(Integer a, Integer b) {
		BiPredicate<Integer, Integer> biPred = (aa, bb) -> aa > bb;
		var tester = biPred.test(a, b);
		String t = tester ? "It is healthy relation" : "It is not so healthy";
		System.out.println(t);
	}

	public List<String> retCom(List<String> a, List<String> b) {
		List<String> li = new ArrayList<String>();
		BiFunction<List<String>, List<String>, List<String>> bif = (p, q) -> {
			for (String j : q) {
				p.add(j);
			}
			return p;
		};
		li = bif.apply(a, b);
		return li;
	}
}
