package com.malam.workeffort.entity.workrequirement;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productId;
    private String name;
    private LocalDate introductionDate;
    private LocalDate salesDiscontinuationDate;
    private LocalDate supportDiscontinuationDate;
    private String comment;

    public Product() {
    }

    public Product(Long id, String productId, String name, LocalDate introductionDate, LocalDate salesDiscontinuationDate, LocalDate supportDiscontinuationDate, String comment) {
        this.id = id;
        this.productId = productId;
        this.name = name;
        this.introductionDate = introductionDate;
        this.salesDiscontinuationDate = salesDiscontinuationDate;
        this.supportDiscontinuationDate = supportDiscontinuationDate;
        this.comment = comment;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getIntroductionDate() {
        return introductionDate;
    }

    public void setIntroductionDate(LocalDate introductionDate) {
        this.introductionDate = introductionDate;
    }

    public LocalDate getSalesDiscontinuationDate() {
        return salesDiscontinuationDate;
    }

    public void setSalesDiscontinuationDate(LocalDate salesDiscontinuationDate) {
        this.salesDiscontinuationDate = salesDiscontinuationDate;
    }

    public LocalDate getSupportDiscontinuationDate() {
        return supportDiscontinuationDate;
    }

    public void setSupportDiscontinuationDate(LocalDate supportDiscontinuationDate) {
        this.supportDiscontinuationDate = supportDiscontinuationDate;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", productId='" + productId + '\'' +
                ", name='" + name + '\'' +
                ", introductionDate=" + introductionDate +
                ", salesDiscontinuationDate=" + salesDiscontinuationDate +
                ", supportDiscontinuationDate=" + supportDiscontinuationDate +
                ", comment='" + comment + '\'' +
                '}';
    }
}
