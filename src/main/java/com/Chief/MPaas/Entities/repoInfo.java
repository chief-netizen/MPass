package com.Chief.MPaas.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.Instant;

@Entity
public class repoInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    public long id;
    public String imageiId;
    public String containerId;
    public String clonedRepoLocation;
    public Instant createdAt;
    public String State;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getImageiId() {
        return imageiId;
    }

    public void setImageiId(String imageiId) {
        this.imageiId = imageiId;
    }

    public String getContainerId() {
        return containerId;
    }

    public void setContainerId(String containerId) {
        this.containerId = containerId;
    }

    public String getClonedRepoLocation() {
        return clonedRepoLocation;
    }

    public void setClonedRepoLocation(String clonedRepoLocation) {
        this.clonedRepoLocation = clonedRepoLocation;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getState() {
        return State;
    }

    public repoInfo(String imageiId, String containerId, String clonedRepoLocation, Instant createdAt, String state) {
        this.imageiId = imageiId;
        this.containerId = containerId;
        this.clonedRepoLocation = clonedRepoLocation;
        this.createdAt = createdAt;
        State = state;
    }

    public void setState(String state) {
        State = state;
    }
}
