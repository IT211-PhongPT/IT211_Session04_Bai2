package com.example.it211_session04_bai2.entity;

public class Order {

    private String orderId;
    private String customerName;
    private String address;
    private String productId;
    private int    quantity;

    public Order(String orderId, String customerName,
                 String address, String productId, int quantity) {
        this.orderId      = orderId;
        this.customerName = customerName;
        this.address      = address;
        this.productId    = productId;
        this.quantity     = quantity;
    }

    public Order() {}

    // Getters (Jackson cần để serialize → JSON response)
    public String getOrderId()      { return orderId;      }
    public String getCustomerName() { return customerName; }
    public String getAddress()      { return address;      }
    public String getProductId()    { return productId;    }
    public int    getQuantity()     { return quantity;     }

    public void setOrderId(String orderId)           { this.orderId = orderId;           }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setAddress(String address)           { this.address = address;           }
    public void setProductId(String productId)       { this.productId = productId;       }
    public void setQuantity(int quantity)            { this.quantity = quantity;         }
}