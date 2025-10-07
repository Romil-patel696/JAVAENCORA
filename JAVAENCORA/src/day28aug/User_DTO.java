package day28aug;

import java.io.Serializable;
import java.util.Objects;

public class User_DTO implements Serializable, Comparable<User_DTO>, Cloneable{
	private  String name;
	private String accountNo;
	private float amount;
	
	public User_DTO() {
		// TODO Auto-generated constructor stub
	}
	public User_DTO(String name, String accountNo, float amount) {
		super();
		this.name = name;
		this.accountNo = accountNo;
		this.amount = amount;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public float getAmount() {
		return amount;
	}
	public void setAmount(float amount) {
		this.amount = amount;
	}
	@Override
	public String toString() {
		return "User_DTO [name=" + name + ", accountNo=" + accountNo + ", amount=" + amount + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(accountNo);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User_DTO other = (User_DTO) obj;
		return Objects.equals(accountNo, other.accountNo);
				
	}
	
	@Override
	public int compareTo(User_DTO o) {
		// TODO Auto-generated method stub
		
		return this.accountNo.compareTo(o.accountNo);
	}
	
	
	
}
