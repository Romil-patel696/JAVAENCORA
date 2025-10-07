package day28aug;

import java.io.Serializable;
import java.util.Objects;

public class DTO_Logger implements Serializable, Comparable<DTO_Logger>, Cloneable{
	
	private static final long serialVersionUID = 1L;
	private int SNo;
	private String accountNo;
	private String details;
	
	public DTO_Logger() {
		// TODO Auto-generated constructor stub
	}
	
	public DTO_Logger(int sNo, String accountNo, String details) {
		super();
		SNo = sNo;
		this.accountNo = accountNo;
		this.details = details;
	}
	
	
	public int getSNo() {
		return SNo;
	}



	public void setSNo(int sNo) {
		SNo = sNo;
	}



	public String getAccountNo() {
		return accountNo;
	}



	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}



	public String getDetails() {
		return details;
	}



	public void setDetails(String details) {
		this.details = details;
	}

	


	@Override
	public int hashCode() {
		return Objects.hash(SNo, accountNo);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		DTO_Logger other = (DTO_Logger) obj;
		return SNo == other.SNo && Objects.equals(accountNo, other.accountNo);
	}



	@Override
	public String toString() {
		return "DTO_Logger [SNo=" + SNo + ", accountNo=" + accountNo + ", details=" + details + "]";
	}



	@Override
	public int compareTo(DTO_Logger o) {	
		return Integer.compare(this.SNo, o.SNo);
	}

	
	
	
}
