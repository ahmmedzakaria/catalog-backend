package com.catalog.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "catalog_category_translations", uniqueConstraints = @UniqueConstraint(columnNames = {"category_id", "locale"}))
public class CatalogCategoryTranslation extends AuditedEntity {
    @Column(name = "category_id", nullable = false)
    private UUID categoryId;
    @Column(name = "locale", nullable = false, length = 16)
    private String locale;
    @Column(name = "name", nullable = false, length = 200)
    private String name;
    @Column(name = "description", columnDefinition = "text")
    private String description;
    @Column(name = "seo_title", length = 255)
    private String seoTitle;
    @Column(name = "seo_description", length = 500)
    private String seoDescription;

    protected CatalogCategoryTranslation() {}
    public UUID getCategoryId() { return categoryId; }
    public String getLocale() { return locale; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getSeoTitle() { return seoTitle; }
    public String getSeoDescription() { return seoDescription; }
}
