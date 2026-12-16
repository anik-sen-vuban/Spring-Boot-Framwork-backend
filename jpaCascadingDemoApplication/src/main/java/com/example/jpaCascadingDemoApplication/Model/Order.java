package com.example.jpaCascadingDemoApplication.Model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table (name = "orders")
public class Order {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    @OneToMany (
        mappedBy = "order",
        cascade = {
            CascadeType.PERSIST,
            CascadeType.REMOVE
        }
    )
    @JsonManagedReference
    private List<OrderItem> items = new ArrayList<>();


    public void addItem(OrderItem item){
        items.add(item);
        item.setOrder(this);
    }

}
