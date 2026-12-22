package com.catalog.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "catalog_categories")
public class CatalogCategory extends AuditedEntity {
    @Column(name = "parent_id")
    private UUID parentId;
    @Column(name = "slug", nullable = false, unique = true, length = 200)
    private String slug;
    @Column(name = "image_media_id")
    private UUID imageMediaId;
    @Column(name = "sort_order", nullable = false)
    private int sortOrder;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ContentStatus status;
    @Version
    @Column(name = "version", nullable = false)
    private long version;

    protected CatalogCategory() {}
    public UUID getParentId() { return parentId; }
    public String getSlug() { return slug; }
    public UUID getImageMediaId() { return imageMediaId; }
    public int getSortOrder() { return sortOrder; }
    public ContentStatus getStatus() { return status; }
    public long getVersion() { return version; }
}
