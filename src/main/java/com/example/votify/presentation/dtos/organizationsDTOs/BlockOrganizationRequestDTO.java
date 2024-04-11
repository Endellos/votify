package com.example.votify.presentation.dtos.organizationsDTOs;

import java.time.LocalDateTime;

public class BlockOrganizationRequestDTO {


    private Boolean isBlocked;
    private long daysBlocked;


    public BlockOrganizationRequestDTO() {

    }

    public Boolean getBlocked() {
        return isBlocked;
    }

    public void setBlocked(Boolean blocked) {
        isBlocked = blocked;
    }

    public long getDaysBlocked() {
        return daysBlocked;
    }

    public void setDaysBlocked(long daysBlocked) {
        this.daysBlocked = daysBlocked;
    }

    public void setDaysBlocked(int daysBlocked) {
        this.daysBlocked = daysBlocked;
    }
}
