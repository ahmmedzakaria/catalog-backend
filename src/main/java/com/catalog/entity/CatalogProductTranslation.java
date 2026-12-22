package com.catalog.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "catalog_product_translations", uniqueConstraints = @UniqueConstraint(columnNames = {"product_id", "locale"}))
public class CatalogProductTranslation extends AuditedEntity {
    @Column(name = "product_id", nullable = false)
    private UUID productId;
    @Column(name = "locale", nullable = false, length = 16)
    private String locale;
    @Column(name = "name", nullable = false, length = 200)
    private String name;
    @Column(name = "short_description", columnDefinition = "text")
    private String shortDescription;
    @Column(name = "description", columnDefinition = "text")
    private String description;
    @Column(name = "seo_title", length = 255)
    private String seoTitle;
    @Column(name = "seo_description", length = 500)
    private String seoDescription;

    protected CatalogProductTranslation() {}
    public UUID getProductId() { return productId; }
    public String getLocale() { return locale; }
    public String getName() { return name; }
    public String getShortDescription() { return shortDescription; }
    public String getDescription() { return description; }
    public String getSeoTitle() { return seoTitle; }
    public String getSeoDescription() { return seoDescription; }
}
