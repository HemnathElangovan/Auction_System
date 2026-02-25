package com.example.auctionsystem.curd4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.auctionsystem.crud3.Item;
import com.example.auctionsystem.crud3.ItemRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BidsServiceImpl implements BidsService {

    @Autowired
    private BidsRepository bidsRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public String placeBid(BidsDTO bidDTO) {
        Optional<Item> itemOptional = itemRepository.findById(bidDTO.getItemId());
        if (itemOptional.isEmpty()) {
            return "Item not found";
        }

        Item item = itemOptional.get();
        if (bidDTO.getBidAmount() <= item.getCurrentPrice()) {
            return "Bid amount must be higher than the current price";
        }

        Bids bid = new Bids();
        bid.setItemId(bidDTO.getItemId());
        bid.setUserId(bidDTO.getUserId());
        bid.setBidAmount(bidDTO.getBidAmount());
        bid.setBidTime(LocalDateTime.now());
        bidsRepository.save(bid);

        item.setCurrentPrice(bidDTO.getBidAmount());
        itemRepository.save(item);

        return "Bid placed successfully";
    }

    @Override
    public BidsDTO getBid(Long id) {
        Optional<Bids> bidOptional = bidsRepository.findById(id);
        if (bidOptional.isPresent()) {
            Bids bid = bidOptional.get();
            BidsDTO bidDTO = new BidsDTO();
            bidDTO.setId(bid.getBidId());
            bidDTO.setItemId(bid.getItemId());
            bidDTO.setUserId(bid.getUserId());
            bidDTO.setBidAmount(bid.getBidAmount());
            bidDTO.setBidTime(bid.getBidTime());
            return bidDTO;
        } else {
            throw new RuntimeException("Bid not found");
        }
    }

    @Override
    public String deleteBid(Long id) {
        if (bidsRepository.existsById(id)) {
            bidsRepository.deleteById(id);
            return "Bid deleted successfully";
        } else {
            return "Bid not found";
        }
    }

    @Override
    public String updateBid(Long id, BidsDTO bidDTO) {
        Optional<Bids> bidOptional = bidsRepository.findById(id);
        if (bidOptional.isPresent()) {
            Bids bid = bidOptional.get();
            bid.setBidAmount(bidDTO.getBidAmount());
            bid.setBidTime(LocalDateTime.now());
            bidsRepository.save(bid);
            return "Bid updated successfully";
        } else {
            return "Bid not found";
        }
    }

    @Override
    public List<BidsDTO> getBidsByItem(Long itemId) {
        List<Bids> bids = bidsRepository.findByItemId(itemId);
        return bids.stream().map(bid -> {
            BidsDTO dto = new BidsDTO();
            dto.setId(bid.getBidId());
            dto.setItemId(bid.getItemId());
            dto.setUserId(bid.getUserId());
            dto.setBidAmount(bid.getBidAmount());
            dto.setBidTime(bid.getBidTime());
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public List<BidsDTO> getBidsByUser(Long userId) {
        List<Bids> bids = bidsRepository.findByUserId(userId);
        return bids.stream().map(bid -> {
            BidsDTO dto = new BidsDTO();
            dto.setId(bid.getBidId());
            dto.setItemId(bid.getItemId());
            dto.setUserId(bid.getUserId());
            dto.setBidAmount(bid.getBidAmount());
            dto.setBidTime(bid.getBidTime());
            return dto;
        }).collect(Collectors.toList());
    }
}
