package com.catalog.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@MappedSuperclass
public abstract class AuditedEntity {
    @Id @Column(nullable = false, updatable = false) protected UUID id;
    @Column(name = "created_at", nullable = false, updatable = false) protected Instant createdAt;
    @Column(name = "updated_at", nullable = false) protected Instant updatedAt;
    @Column(name = "created_by", nullable = false, updatable = false, length = 160) protected String createdBy;
    @Column(name = "updated_by", nullable = false, length = 160) protected String updatedBy;

    protected AuditedEntity() {}
    public UUID getId() { return id; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public String getCreatedBy() { return createdBy; }
    public String getUpdatedBy() { return updatedBy; }
}
