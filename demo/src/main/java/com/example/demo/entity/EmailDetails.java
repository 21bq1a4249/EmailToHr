package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class EmailDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;

    @Column(length = 5000)
    private String message;

    private String recipients; // comma-separated emails

    private String attachmentPath;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getRecipients() {
		return recipients;
	}

	public void setRecipients(String recipients) {
		this.recipients = recipients;
	}

	public String getAttachmentPath() {
		return attachmentPath;
	}

	public void setAttachmentPath(String attachmentPath) {
		this.attachmentPath = attachmentPath;
	}

	@Override
	public String toString() {
		return "EmailDetails [id=" + id + ", subject=" + subject + ", message=" + message + ", recipients=" + recipients
				+ ", attachmentPath=" + attachmentPath + "]";
	}

    // getters and setters
    
}
