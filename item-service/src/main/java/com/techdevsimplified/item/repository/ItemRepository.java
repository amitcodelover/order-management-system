package com.techdevsimplified.item.repository;

import com.techdevsimplified.item.model.Item;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ItemRepository extends MongoRepository<Item, String> {
}
