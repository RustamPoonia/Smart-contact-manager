package com.scm.forms;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Component
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MessageForm {
    @NotBlank(message = "email is required")
    @Email(message = "Invalid Email Address")
    private String sendToEmail;

    @NotBlank(message = "subject is required")
    private String subject;
    
    private String message;
}
