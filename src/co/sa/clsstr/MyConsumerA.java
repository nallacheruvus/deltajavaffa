package co.sa.clsstr;

import java.util.function.Consumer;

public class MyConsumerA implements Consumer<Integer> {
	@Override
	public void accept(Integer t) {
		System.out.println(t);
	}
}
