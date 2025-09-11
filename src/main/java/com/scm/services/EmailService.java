package com.scm.services;

public interface EmailService {

    boolean sendEmail(String to, String subject, String body);

    void sendEmailWithHtml();

    void sendEmailEithAttachment();
}
