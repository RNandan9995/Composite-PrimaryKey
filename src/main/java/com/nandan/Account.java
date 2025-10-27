package com.nandan;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class Account {

	@EmbeddedId
	private AccountPK accountPK;
	private String AccountHolderName;
	private String AccountType;
	private String Branch;
	
	

}
