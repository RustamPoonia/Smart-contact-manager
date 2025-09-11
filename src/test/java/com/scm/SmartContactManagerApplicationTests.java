package com.scm;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.scm.services.EmailService;

@SpringBootTest
class SmartContactManagerApplicationTests {

	@Autowired
	private EmailService eService;

	@Test
	void contextLoads() {
	}

	@Test
	void sendEmailTest(){
		eService.sendEmail("rustampoonia@gmail.com", "Testing email Service", "Just testing email service o verify your account");
	}
}
