package com.nandan;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {

		ConfigurableApplicationContext ctxt = SpringApplication.run(Application.class, args);

		AccountRepository repo = ctxt.getBean(AccountRepository.class);

		// Setting composite keys AccountPK pk = new AccountPK();

		AccountPK pk = new AccountPK();
		pk.setAccoundId(101);
		pk.setAccountNumber(63021585);

		// Setting Entity Data Account account = new Account();
		Account account = new Account();
		account.setAccountHolderName("Rahul Parmar");
		account.setAccountType("Saving");
		account.setBranch("Shujalpur");
		account.setAccountPK(pk);

		repo.save(account);

		/*
		 * AccountPK pk = new AccountPK(); pk.setAccoundId(101);
		 * pk.setAccountNumber(63021585);
		 * 
		 * List<Account> findAll = repo.findAll(); for(Object o:findAll) {
		 * System.out.println(o);
		 */
	}
}
