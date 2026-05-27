package co.sa.cls;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import co.sa.inte.IFaceFunC;
import co.sa.inte.IFaceFunD;

public class MyClsE {
	public static void main(String[] args) {
		IFaceFunD fund=(new MyUtilClsA())::retCom;// non static method call
		List<String> bList=List.of("Einstein", "Newton", "Sophocles", "Graham Bell", "Edison");
		List<String> aList=List.of("Varahamihira", "Aryabhatta", "Mahavira", "Bhaskaracharya", "Charakha");
		List<String> cList=new ArrayList<String>();
		for(String j:aList) {
			cList.add(j);
		}
		List li= fund.retListComb(cList, bList);
		Iterator itr=li.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

	private static void methROne() {
		IFaceFunC cc = (new MyUtilClsA())::secMeth;// non static method call
		cc.methDep(21, 2);
	}
}
