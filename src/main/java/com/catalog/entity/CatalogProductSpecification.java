package com.catalog.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "catalog_product_specifications")
public class CatalogProductSpecification extends AuditedEntity {
    @Column(name = "product_id", nullable = false)
    private UUID productId;
    @Column(name = "locale", nullable = false, length = 16)
    private String locale;
    @Column(name = "label", nullable = false, length = 200)
    private String label;
    @Column(name = "value", nullable = false, columnDefinition = "text")
    private String value;
    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    protected CatalogProductSpecification() {}
    public UUID getProductId() { return productId; }
    public String getLocale() { return locale; }
    public String getLabel() { return label; }
    public String getValue() { return value; }
    public int getSortOrder() { return sortOrder; }
}
