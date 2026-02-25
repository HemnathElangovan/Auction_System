package com.example.auctionsystem.curd4;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "bids")
public class Bids {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bidId;
    @Column(name = "item_id", nullable = false)
    private Long itemId;
    @Column(name = "user_id", nullable = false)
    private Long userId;
    @Column(name = "bid_amount", nullable = false)
    private Double bidAmount;
    @Column(name = "bid_time")
    private LocalDateTime bidTime;
    public Long getBidId() {
        return bidId;
    }
    public void setBidId(Long bidId) {
        this.bidId = bidId;
    }
    public Long getItemId() {
        return itemId;
    }
    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public Double getBidAmount() {
        return bidAmount;
    }
    public void setBidAmount(Double bidAmount) {
        this.bidAmount = bidAmount;
    }
    public LocalDateTime getBidTime() {
        return bidTime;
    }
    public void setBidTime(LocalDateTime bidTime) {
        this.bidTime = bidTime;
    }
}
