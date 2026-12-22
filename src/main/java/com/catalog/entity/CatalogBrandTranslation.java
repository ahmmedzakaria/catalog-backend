package com.catalog.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "catalog_brand_translations", uniqueConstraints = @UniqueConstraint(columnNames = {"brand_id", "locale"}))
public class CatalogBrandTranslation extends AuditedEntity {
    @Column(name = "brand_id", nullable = false)
    private UUID brandId;
    @Column(name = "locale", nullable = false, length = 16)
    private String locale;
    @Column(name = "name", nullable = false, length = 200)
    private String name;
    @Column(name = "description", columnDefinition = "text")
    private String description;

    protected CatalogBrandTranslation() {}
    public UUID getBrandId() { return brandId; }
    public String getLocale() { return locale; }
    public String getName() { return name; }
    public String getDescription() { return description; }
}
