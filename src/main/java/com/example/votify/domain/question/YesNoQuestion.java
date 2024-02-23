package com.example.votify.domain.question;
import jakarta.persistence.Entity;
@Entity
public class YesNoQuestion extends Question{
    private Boolean isYes;
    public Boolean getIsYes() {
        return isYes;
    }
    public void setIsYes(Boolean isYes) {
        this.isYes = isYes;
    }
    public YesNoQuestion() {
        super();
    }
}