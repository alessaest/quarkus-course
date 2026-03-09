package org.agoncal.quarkus.jdbc;

import java.time.Instant;

public class Artist {

    private Long id;
    private String name;
    private String bio;
    private Instant createdDate = Instant.now();

    public Artist() {

    }
    public Artist(String name, String bio) {
        this.name = name;
        this.bio = bio;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBio() {
        return bio;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setBio(String string) {
        this.bio = string;
    }
}
