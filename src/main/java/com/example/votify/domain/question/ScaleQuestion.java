package com.example.votify.domain.question;

public class ScaleQuestion extends Question{
    private Integer scale;
    public Integer getScale() {
        return scale;
    }
    public void setScale(Integer scale) {
        this.scale = scale;
    }
    public ScaleQuestion() {
        super();
    }
}