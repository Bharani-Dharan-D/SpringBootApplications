package com.mail;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailController {
	@Autowired private MailService e; 
	@PostMapping(value="/sendMail")
	public String sendMailAttachment(@RequestBody EmailEntity details) {
		
		String s=e.sendMailAttachment(details);
		return s;
	}

}
