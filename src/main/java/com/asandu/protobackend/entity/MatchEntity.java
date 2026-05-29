package com.asandu.protobackend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "matches")
public class MatchEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String gameName;

    private Integer score;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    public MatchEntity() {
    }

    public MatchEntity(String gameName, Integer score, UserEntity user) {
        this.gameName = gameName;
        this.score = score;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }
}
