package com.icet.Repository;

import com.icet.Entity.ItemEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ItemRepository extends CrudRepository<ItemEntity,Integer> {
    List<ItemEntity> findByName(String name);
}
