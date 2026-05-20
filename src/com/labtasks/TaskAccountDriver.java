package com.labtasks;

public class TaskAccountDriver {

	public static void main(String[] args) {

		TaskAccount t = new TaskAccount("SBI", "SBIN000675");

		t.setAccountNo(3456789356789L);
		System.out.println("Bank Account Number:" + t.getAccountNo());

		t.setCustomerName("Rajashekar");
		System.out.println("Customer Name:" + t.getCustomerName());

		System.out.println("Bank Account Name:" + t.getBankName());
		System.out.println("Bank Account IFSC Code:" + t.getIfsc());

	}

}
