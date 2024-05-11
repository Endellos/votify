package com.example.votify.presentation.dtos.proposalsDTOs;

public class CommentResponseDTO {

    private Long id;

    private String email;

    private String commentTxt;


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

    public String getCommentTxt() {
        return commentTxt;
    }

    public void setCommentTxt(String commentTxt) {
        this.commentTxt = commentTxt;
    }


    @Override
    public String toString() {
        return "CommentResponseDTO{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", commentTxt='" + commentTxt + '\'' +
                '}';
    }
}
