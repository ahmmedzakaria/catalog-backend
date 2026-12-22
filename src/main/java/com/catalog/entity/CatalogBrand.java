package com.catalog.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "catalog_brands")
public class CatalogBrand extends AuditedEntity {
    @Column(name = "slug", nullable = false, unique = true, length = 200)
    private String slug;
    @Column(name = "logo_media_id")
    private UUID logoMediaId;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ContentStatus status;
    @Version
    @Column(name = "version", nullable = false)
    private long version;

    protected CatalogBrand() {}
    public String getSlug() { return slug; }
    public UUID getLogoMediaId() { return logoMediaId; }
    public ContentStatus getStatus() { return status; }
    public long getVersion() { return version; }
}
