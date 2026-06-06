package com.example.hamburgueriaz.domain.model;

import static java.lang.System.currentTimeMillis;

import android.annotation.SuppressLint;

import androidx.annotation.NonNull;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/**
 * Modelo de Domínio: Pedido com ID Único
 */
public class Order {
    
    private final String orderId;
    private final long createdAt;
    private final String clientName;
    private final boolean bacon;
    private final boolean cheese;
    private final boolean onionRings;
    private final int quantity;

    public Order(String clientName, boolean bacon, boolean cheese, boolean onionRings, int quantity) {
        this.orderId = UUID.randomUUID().toString();
        this.createdAt = currentTimeMillis();
        this.clientName = clientName;
        this.bacon = bacon;
        this.cheese = cheese;
        this.onionRings = onionRings;
        this.quantity = quantity;
    }

    public Order(String orderId, long createdAt, String clientName, boolean bacon, boolean cheese, 
                 boolean onionRings, int quantity) {
        this.orderId = orderId;
        this.createdAt = createdAt;
        this.clientName = clientName;
        this.bacon = bacon;
        this.cheese = cheese;
        this.onionRings = onionRings;
        this.quantity = quantity;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getOrderIdShort() {
        return orderId.substring(0, 8).toUpperCase();
    }

    public String getFormattedOrderId() {
        return String.format("PEDIDO #%s", getOrderIdShort());
    }

    public String getCreatedAtFormatted() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date(createdAt));
    }

    public String getClientName() {
        return clientName;
    }

    public boolean hasBacon() {
        return bacon;
    }

    public boolean hasCheese() {
        return cheese;
    }

    public boolean hasOnionRings() {
        return onionRings;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isValid() {
        return clientName != null && 
               !clientName.trim().isEmpty() && 
               quantity >= 1 && 
               orderId != null && 
               !orderId.isEmpty();
    }

    @SuppressLint("DefaultLocale")
    @NonNull
    @Override
    public String toString() {
        return String.format("Order{id='%s', name='%s', bacon=%b, cheese=%b, onionRings=%b, qty=%d}",
                orderId, clientName, bacon, cheese, onionRings, quantity);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Order)) {
            return false;
        }
        Order other = (Order) obj;
        return this.orderId.equals(other.orderId);
    }

    @Override
    public int hashCode() {
        return orderId.hashCode();
    }
}
