package com.mail;

import jakarta.persistence.Entity;

//import lombok.AllArgsconstructor;
//import lombok.Data;
//import lombok.NoArgsconstructor;
//@Data
//@AllArgsconstructor
//@NoArgsconstructor
@Entity
public class EmailEntity {
	private String recipient;
	private String msgBody;
	private String Subject;
	private String attachment;
	public String getRecipient() {
		return recipient;
	}
	public void setRecipient(String recipient) {
		this.recipient = recipient;
	}
	public String getMsgBody() {
		return msgBody;
	}
	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}
	public String getSubject() {
		return Subject;
	}
	public void setSubject(String subject) {
		Subject = subject;
	}
	public String getAttachment() {
		return attachment;
	}
	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}
	
	

}
