package com.catalog.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "catalog_product_media", uniqueConstraints = @UniqueConstraint(columnNames = {"product_id", "media_id", "role"}))
public class CatalogProductMedia extends AuditedEntity {
    @Column(name = "product_id", nullable = false)
    private UUID productId;
    @Column(name = "media_id", nullable = false)
    private UUID mediaId;
    @Column(name = "role", nullable = false, length = 20)
    private String role;
    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    protected CatalogProductMedia() {}
    public UUID getProductId() { return productId; }
    public UUID getMediaId() { return mediaId; }
    public String getRole() { return role; }
    public int getSortOrder() { return sortOrder; }
}
