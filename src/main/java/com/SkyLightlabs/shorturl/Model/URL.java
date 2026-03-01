package com.SkyLightlabs.shorturl.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "urls",
    uniqueConstraints = @UniqueConstraint(columnNames = "shortCode")
)
public class URL {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;//to be sent as R

    public URL() {
    }

    private int userId;

    @Column(nullable = false)
    private String longUrl;//to be sent as R

    @Column(nullable = false)
    private String shortCode;//to be sent as R

    private LocalDateTime createdAt;//to be sent as R
    private LocalDateTime expiresAt;//to be sent as R
    private long clickCount;//to be sent as R

    private boolean active;//to be sent as R
    private boolean deleted;

    private boolean custom;//to be sent as R

    public int getId() {
        return id;
    }

    public URL setId(int id) {
        this.id = id;
        return this;
    }

    public int getUserId() {
        return userId;
    }

    public URL setUserId(int userId) {
        this.userId = userId;
        return this;
    }

    public String getLongUrl() {
        return longUrl;
    }

    public URL setLongUrl(String longUrl) {
        this.longUrl = longUrl;
        return this;
    }

    public String getShortCode() {
        return shortCode;
    }

    public URL setShortCode(String shortCode) {
        this.shortCode = shortCode;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public URL setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public URL setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public long getClickCount() {
        return clickCount;
    }

    public URL setClickCount(long clickCount) {
        this.clickCount = clickCount;
        return this;
    }
    public void click(){
        clickCount++;
    }
    public boolean isActive() {
        return active;
    }

    public URL setActive(boolean active) {
        this.active = active;
        return this;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public URL setDeleted(boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public boolean isCustom() {
        return custom;
    }

    public URL setCustom(boolean custom) {
        this.custom = custom;
        return this;
    }

    public URL(String longUrl, String shortCode, LocalDateTime expiresAt, boolean custom) {
        this.longUrl = longUrl;
        this.shortCode = shortCode;
        this.expiresAt = expiresAt;
        this.custom = custom;
    }

    
}
