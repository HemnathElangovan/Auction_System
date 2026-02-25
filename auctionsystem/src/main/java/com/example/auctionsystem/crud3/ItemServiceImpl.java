package com.example.auctionsystem.crud3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public String createItem(ItemDTO itemDTO) {
        Item item = new Item();
        item.setName(itemDTO.getName());
        item.setDescription(itemDTO.getDescription());
        item.setStartingPrice(itemDTO.getStartingPrice());
        item.setCurrentPrice(itemDTO.getStartingPrice());  // Initial price = starting price
        item.setAuctionEndTime(itemDTO.getAuctionEndTime());
        item.setSellerId(itemDTO.getSellerId());
        itemRepository.save(item);
        return "Item Created Successfully";
    }

    @Override
    public ItemDTO getItem(Long id) {
        Optional<Item> itemOptional = itemRepository.findById(id);
        if (itemOptional.isPresent()) {
            Item item = itemOptional.get();
            ItemDTO itemDTO = new ItemDTO();
            itemDTO.setId(item.getItemId());
            itemDTO.setName(item.getName());
            itemDTO.setDescription(item.getDescription());
            itemDTO.setStartingPrice(item.getStartingPrice());
            itemDTO.setCurrentPrice(item.getCurrentPrice());
            itemDTO.setAuctionEndTime(item.getAuctionEndTime());
            itemDTO.setSellerId(item.getSellerId());
            return itemDTO;
        } else {
            throw new RuntimeException("Item not found");
        }
    }

    @Override
    public String deleteItem(Long id) {
        if (itemRepository.existsById(id)) {
            itemRepository.deleteById(id);
            return "Item Deleted Successfully";
        } else {
            return "Item Not Found";
        }
    }

    @Override
    public String updateItem(Long id, ItemDTO itemDTO) {
        Optional<Item> itemOptional = itemRepository.findById(id);
        if (itemOptional.isPresent()) {
            Item item = itemOptional.get();
            item.setName(itemDTO.getName());
            item.setDescription(itemDTO.getDescription());
            item.setStartingPrice(itemDTO.getStartingPrice());
            item.setCurrentPrice(itemDTO.getCurrentPrice());
            item.setAuctionEndTime(itemDTO.getAuctionEndTime());
            item.setSellerId(itemDTO.getSellerId());
            itemRepository.save(item);
            return "Item Updated Successfully";
        } else {
            return "Item Not Found";
        }
    }

    @Override
    public List<ItemDTO> getAllItems() {
        List<Item> items = itemRepository.findAll();
        return items.stream().map(item -> {
            ItemDTO dto = new ItemDTO();
            dto.setId(item.getItemId());
            dto.setName(item.getName());
            dto.setDescription(item.getDescription());
            dto.setStartingPrice(item.getStartingPrice());
            dto.setCurrentPrice(item.getCurrentPrice());
            dto.setAuctionEndTime(item.getAuctionEndTime());
            dto.setSellerId(item.getSellerId());
            return dto;
        }).collect(Collectors.toList());
    }
}