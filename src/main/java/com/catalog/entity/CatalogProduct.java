package com.catalog.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "catalog_products")
public class CatalogProduct extends AuditedEntity {
    @Column(name = "category_id", nullable = false)
    private UUID categoryId;
    @Column(name = "brand_id")
    private UUID brandId;
    @Column(name = "slug", nullable = false, unique = true, length = 200)
    private String slug;
    @Column(name = "sku", length = 100)
    private String sku;
    @Column(name = "sort_order", nullable = false)
    private int sortOrder;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ContentStatus status;
    @Version
    @Column(name = "version", nullable = false)
    private long version;

    protected CatalogProduct() {}
    public UUID getCategoryId() { return categoryId; }
    public UUID getBrandId() { return brandId; }
    public String getSlug() { return slug; }
    public String getSku() { return sku; }
    public int getSortOrder() { return sortOrder; }
    public ContentStatus getStatus() { return status; }
    public long getVersion() { return version; }
}
