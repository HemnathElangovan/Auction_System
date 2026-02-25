package com.example.auctionsystem.crud3;
import jakarta.persistence.*;
@Entity
@Table(name = "items")
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @Column(name = "starting_price")
    private Double startingPrice;
    @Column(name = "current_price")
    private Double currentPrice;
    @Column(name = "auction_end_time")
    private String auctionEndTime;
    @Column(name = "seller_id")
    private Long sellerId;
    public Long getItemId() {
        return itemId;
    }
    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Double getStartingPrice() {
        return startingPrice;
    }
    public void setStartingPrice(Double startingPrice) {
        this.startingPrice = startingPrice;
    }
    public Double getCurrentPrice() {
        return currentPrice;
    }
    public void setCurrentPrice(Double currentPrice) {
        this.currentPrice = currentPrice;
    }
    public String getAuctionEndTime() {
        return auctionEndTime;
    }
    public void setAuctionEndTime(String auctionEndTime) {
        this.auctionEndTime = auctionEndTime;
    }
    public Long getSellerId() {
        return sellerId;
    }
    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }
}
