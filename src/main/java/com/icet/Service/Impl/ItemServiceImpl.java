package com.icet.Service.Impl;

import com.icet.DTO.ItemDTO;
import com.icet.Entity.ItemEntity;
import com.icet.Repository.ItemRepository;
import com.icet.Service.ItemService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private  final ItemRepository repository;

    ModelMapper mapper=new ModelMapper();
    @Override
    public void addItem(ItemDTO itemDTO) {
        repository.save(mapper.map(itemDTO,ItemEntity.class));
    }

    @Override
    public boolean updateItem(Integer id, ItemDTO itemDTO) {
        Optional<ItemEntity> searchById=repository.findById(id);
        if (searchById.isPresent()){
            ItemEntity itemEntity=searchById.get();
            itemEntity.setName(itemDTO.getName());
            itemEntity.setDescription(itemDTO.getDescription());
            itemEntity.setPrice(itemDTO.getPrice());
            itemEntity.setQuantity(itemDTO.getQuantity());
            repository.save(itemEntity);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteItem(Integer id) {
         repository.deleteById(id);
         return true;
    }

    @Override
    public List<ItemDTO> getAll() {
        Iterable<ItemEntity> all = repository.findAll();
        ArrayList<ItemDTO> ItemList = new ArrayList<>();
        all.forEach(itemEntity -> ItemList.add(mapper.map(itemEntity, ItemDTO.class)));
        return ItemList;

    }

    @Override
    public ItemDTO searchById(Integer id) {
        return  mapper.map(repository.findById(id), ItemDTO.class);
    }

    @Override
    public List<ItemDTO> searchByName(String name) {
        List<ItemEntity> ItemEntityList = repository.findByName(name);
        ArrayList<ItemDTO> ItemList = new ArrayList<>();
        ItemEntityList.forEach(itemEntity -> ItemList.add(mapper.map(itemEntity, ItemDTO.class)));
        return ItemList;
    }
}
