package com.icet.Service;

import com.icet.DTO.ItemDTO;

import java.util.List;

public interface ItemService {
    void addItem(ItemDTO itemDTO);
    boolean updateItem(Integer id,ItemDTO itemDTO);
    boolean deleteItem(Integer id);
    List<ItemDTO> getAll();
    ItemDTO searchById(Integer id);
    List<ItemDTO> searchByName(String name);
}
