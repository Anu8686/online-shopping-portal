package com.furni.pojo;

public class Product {
    private int pid;
    private String pname;
    private String description;
    private double price;
    private int quantity;
    private String imageUrl;
    private int cid;

    public Product() {}

    public Product(int pid, String pname, String description, double price, int quantity, String imageUrl, int cid) {
        this.pid = pid;
        this.pname = pname;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.imageUrl = imageUrl;
        this.cid = cid;
    }

    // Getters and Setters
    public int getPid() { return pid; }
    public void setPid(int pid) { this.pid = pid; }

    public String getPname() { return pname; }
    public void setPname(String pname) { this.pname = pname; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public int getCid() { return cid; }
    public void setCid(int cid) { this.cid = cid; }
}