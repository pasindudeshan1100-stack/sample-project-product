package com.icet.Controller;

import com.icet.DTO.ItemDTO;
import com.icet.Service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping("/item")
public class ItemController {

    private final ItemService service;

    @PostMapping("/add")
    public  void addItem(@RequestBody ItemDTO itemDTO){
        service.addItem(itemDTO);
    }
    @PutMapping("/update/{id}")
    public boolean updateItem(@PathVariable Integer id,@RequestBody ItemDTO itemDTO){
        return service.updateItem(id,itemDTO);

    }
    @DeleteMapping("/delete/{id}")
    public  boolean deleteItem(@PathVariable Integer id){
        return service.deleteItem(id);
    }
    @GetMapping("/all")
    public  List<ItemDTO> getAll(){
        return service.getAll();
    }
    @GetMapping("search-by-id/{id}")
    public ItemDTO searchById(@PathVariable Integer id){
        return service.searchById(id);
    }
    @GetMapping("/search-by-name/{name}")
    public List<ItemDTO> searchByName(@PathVariable String name){
        return service.searchByName(name);
    }
}
