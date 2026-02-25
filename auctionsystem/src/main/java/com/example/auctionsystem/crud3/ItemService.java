package com.example.auctionsystem.crud3;
import java.util.List;
public interface ItemService {
    String createItem(ItemDTO itemDTO);
    ItemDTO getItem(Long id);
    String deleteItem(Long id);
    String updateItem(Long id, ItemDTO itemDTO);
    List<ItemDTO> getAllItems();
}

