package com.example.votify.domain.project;

/**
 * The ProjectStatus enum represents the various statuses that a project can have within the Votify application.
 * It defines the following possible statuses:
 * - ONGOING: The project is currently in progress.
 * - COMPLETED: The project has been finished.
 * - PENDING: The project is awaiting initiation or approval.
 * - CANCELLED: The project has been terminated before completion.
 */
public enum ProjectStatus {
    ONGOING,
    COMPLETED,
    PENDING,
    CANCELLED;
}
