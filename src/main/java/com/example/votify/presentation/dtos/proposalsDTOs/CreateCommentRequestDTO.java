package com.example.votify.presentation.dtos.proposalsDTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateCommentRequestDTO {

    @NotNull(message = "Email must be provided!")
    @Email(message = "Email format is wrong e.g example@email.com")
    private String email;

    @NotNull(message = "Comment text must be provided!")
    @NotBlank(message = "Comment can't be empty")
    private String commentTxt;


    public CreateCommentRequestDTO() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCommentTxt() {
        return commentTxt;
    }

    public void setCommentTxt(String commentTxt) {
        this.commentTxt = commentTxt;
    }


    @Override
    public String toString() {
        return "CreateCommentRequestDTO{" +
                "email='" + email + '\'' +
                ", commentTxt='" + commentTxt + '\'' +
                '}';
    }
}
