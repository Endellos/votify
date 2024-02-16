package com.example.votify.domain.entities;

import com.example.votify.domain.ValueObjects.Image;
import com.example.votify.domain.ValueObjects.Video;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.awt.*;

@Entity
public class Statement {
    @Id
    private Long id;

    private String statement;

    private Image staticVisual;

    private Video dynamicVisual;

}
