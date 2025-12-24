package org.cwa.oderservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders") // "order" est un mot réservé SQL, donc on met "orders" au pluriel
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId; // Qui a passé la commande ?
    private String product;
    private int quantity;

    // Constructeur vide (obligatoire pour JPA)
    public Order() {}

    // Constructeur normal
    public Order(Long userId, String product, int quantity) {
        this.userId = userId;
        this.product = product;
        this.quantity = quantity;
    }

    // Getters et Setters (Génère-les avec Alt+Inser ou clic droit -> Generate)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}