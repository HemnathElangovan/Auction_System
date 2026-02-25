package com.example.auctionsystem.curd4;
import java.util.List;
public interface BidsService {
    String placeBid(BidsDTO bidDTO);
    BidsDTO getBid(Long id);
    String deleteBid(Long id);
    String updateBid(Long id, BidsDTO bidDTO);
    List<BidsDTO> getBidsByItem(Long itemId);
    List<BidsDTO> getBidsByUser(Long userId);
}
