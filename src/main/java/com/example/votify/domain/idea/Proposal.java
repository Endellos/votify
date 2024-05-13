package com.example.votify.domain.idea;


import com.example.votify.domain.project.Subtheme;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Proposal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contactEmail;

    private String description;

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private ProposalStatus proposalStatus;

    private LocalDateTime creationTime;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subtheme_id")
    private Subtheme subtheme;

    private int likeNumber;

    @OneToMany(mappedBy = "proposal", cascade = CascadeType.ALL)
    private List<Comment> comments;

    @OneToMany(mappedBy = "proposal", cascade = CascadeType.ALL)
    private List<Report> reports;

    public Proposal() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProposalStatus getProposalStatus() {
        return proposalStatus;
    }

    public void setProposalStatus(ProposalStatus proposalStatus) {
        this.proposalStatus = proposalStatus;
    }

    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(LocalDateTime proposalStart) {
        this.creationTime = proposalStart;
    }


    public int getLikeNumber() {
        return likeNumber;
    }

    public void setLikeNumber(int likeNumber) {
        this.likeNumber = likeNumber;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public List<Report> getReports() {
        return reports;
    }

    public void setReports(List<Report> reports) {
        this.reports = reports;
    }

    public Subtheme getSubtheme() {
        return subtheme;
    }

    public void setSubtheme(Subtheme subtheme) {
        this.subtheme = subtheme;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override
    public String toString() {
        return "Proposal{" +
                "id=" + id +
                ", contactInfo=" + contactEmail +
                ", description='" + description + '\'' +
                ", proposalStatus=" + proposalStatus +
                ", proposalStart=" + creationTime +
                ", likeNumber=" + likeNumber +
                '}';
    }
}
