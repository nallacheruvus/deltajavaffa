package co.sa.dal;

import java.util.ArrayList;
import java.util.List;

public class BaListCrea {
	public List<BankAccount> retList() {
		List<BankAccount> li = new ArrayList<BankAccount>();
		int[] arr1 = { 1, 2, 3, 4, 5 };
		String[] arr2 = { "IOB", "ICICI", "HDFC", "UBI", "SBI" };
		String[] arr3 = { "Ganesh", "Manish", "Meenal", "Laxmi", "Ali" };
		double[] arr4 = { 210000, 320000, 540000, 780000, 650000 };
		for (int i = 0; i < arr1.length; i++) {
			li.add(new BankAccount(arr1[i], arr2[i], arr3[i], arr4[i]));
		}
		return li;
	}
}
