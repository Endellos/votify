package com.example.votify.presentation.dtos.proposalsDTOs;

public class CommentResponseDTO {

    private Long id;

    private String email;

    private String text;


    public CommentResponseDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }


    @Override
    public String toString() {
        return "CommentResponseDTO{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", commentTxt='" + text + '\'' +
                '}';
    }
}
