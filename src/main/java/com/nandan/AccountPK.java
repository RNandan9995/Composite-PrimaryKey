package com.nandan;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class AccountPK implements Serializable {

	private Integer AccoundId;
	private Integer AccountNumber;
	
	
}
