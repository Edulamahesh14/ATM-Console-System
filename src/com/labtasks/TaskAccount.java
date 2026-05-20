package com.labtasks;

public class TaskAccount {
	private long AccountNo;
	private final String BankName;
	private String CustomerName;
	private final String Ifsc;

	public TaskAccount(String BankName, String Ifsc) {
		this.BankName = BankName;
		this.Ifsc = Ifsc;
	}

	public long getAccountNo() {
		return AccountNo;
	}

	public void setAccountNo(long accountNo) {
		AccountNo = accountNo;
	}

	public String getBankName() {
		return BankName;
	}

	public String getCustomerName() {
		return CustomerName;
	}

	public void setCustomerName(String customerName) {
		CustomerName = customerName;
	}

	public String getIfsc() {
		return Ifsc;
	}

}
