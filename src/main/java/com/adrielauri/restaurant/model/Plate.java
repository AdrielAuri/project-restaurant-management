package com.adrielauri.restaurant.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;

@Entity
public class Plate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Cannot be empty")
    @Column(nullable = false, length = 100)
    private String plateName;

    @NotBlank(message = "Cannot be empty")
    @Column(nullable = false, length = 500)
    private String description;

    @NotNull(message = "The price is required")
    @Positive(message = "The price must be greater than zero")
    @Column(precision = 10, scale = 2, nullable = false) // Quantidade de digitos | casas decimais | impede valor null no BD
    @Digits(integer = 8, fraction = 2, message = "The price has an invalid format ")
    private BigDecimal price;

//  Indica ao banco de dados como um enum será convertido e armazenado
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Availability availability;

    @NotBlank(message = "Must contain the URL link")
    @Column(nullable = false, length = 255)
    @URL(message = "provide a valid URL")
    private String imageUrl;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlateName() {
        return plateName;
    }

    public void setPlateName(String plateName) {
        this.plateName = plateName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Availability getAvailability() {
        return availability;
    }

    public void setAvailability(Availability availability) {
        this.availability = availability;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override
    public String toString() {
        return "Plate{" +
                "id=" + id +
                ", plateName='" + plateName + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", category=" + category +
                ", availability=" + availability +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}
