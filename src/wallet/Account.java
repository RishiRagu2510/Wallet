package wallet;

import java.sql.Date;

public class Account {
	 private String firstName;
	 private String lastName;
	 private String phoneNumber;
	 private String city;
	 private String bankName;
	 private String accountNumber;
	 private String ifscCode;
	 private double totalBalance;
	 private Date createdAt;
	 public Account(String firstName, String lastName, String phoneNumber, String city, String bankName,
			String accountNumber, String ifscCode, double totalBalance, Date createdAt) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.phoneNumber = phoneNumber;
		this.city = city;
		this.bankName = bankName;
		this.accountNumber = accountNumber;
		this.ifscCode = ifscCode;
		this.totalBalance = totalBalance;
		this.createdAt = createdAt;
	 }
	 public String getFirstName() {
		 return firstName;
	 }
	 public void setFirstName(String firstName) {
		 this.firstName = firstName;
	 }
	 public String getLastName() {
		 return lastName;
	 }
	 public void setLastName(String lastName) {
		 this.lastName = lastName;
	 }
	 public String getPhoneNumber() {
		 return phoneNumber;
	 }
	 public void setPhoneNumber(String phoneNumber) {
		 this.phoneNumber = phoneNumber;
	 }
	 public String getCity() {
		 return city;
	 }
	 public void setCity(String city) {
		 this.city = city;
	 }
	 public String getBankName() {
		 return bankName;
	 }
	 public void setBankName(String bankName) {
		 this.bankName = bankName;
	 }
	 public String getAccountNumber() {
		 return accountNumber;
	 }
	 public void setAccountNumber(String accountNumber) {
		 this.accountNumber = accountNumber;
	 }
	 public String getIfscCode() {
		 return ifscCode;
	 }
	 public void setIfscCode(String ifscCode) {
		 this.ifscCode = ifscCode;
	 }
	 public double getTotalBalance() {
		 return totalBalance;
	 }
	 public void setTotalBalance(double totalBalance) {
		 this.totalBalance = totalBalance;
	 }
	 public Date getCreatedAt() {
		 return createdAt;
	 }
	 public void setCreatedAt(Date createdAt) {
		 this.createdAt = createdAt;
	 }
	 
	 
}
