package co.sa.dal;

public class BankAccount {
	@Override
	public String toString() {
		return "BankAccount [bid=" + bid + ", bname=" + bname + ", aname=" + aname + ", bal=" + bal + "]";
	}

	public BankAccount(int bid, String bname, String aname, double bal) {
		super();
		this.bid = bid;
		this.bname = bname;
		this.aname = aname;
		this.bal = bal;
	}

	private int bid;

	public int getBid() {
		return bid;
	}

	public void setBid(int bid) {
		this.bid = bid;
	}

	public String getBname() {
		return bname;
	}

	public void setBname(String bname) {
		this.bname = bname;
	}

	public String getAname() {
		return aname;
	}

	public void setAname(String aname) {
		this.aname = aname;
	}

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}

	private String bname;
	private String aname;
	private double bal;

}
