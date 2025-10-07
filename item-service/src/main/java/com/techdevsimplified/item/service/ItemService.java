package com.techdevsimplified.item.service;

import com.techdevsimplified.item.dto.ItemRequest;
import com.techdevsimplified.item.dto.ItemResponse;
import com.techdevsimplified.item.model.Item;
import com.techdevsimplified.item.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemService {

    private final ItemRepository itemRepository;

    public void createItem(ItemRequest itemRequest) {
        Item item = Item.builder()
                .name(itemRequest.name())
                .description(itemRequest.description())
                .skuCode(itemRequest.skuCode())
                .price(itemRequest.price())
                .build();
        itemRepository.save(item);
        log.info("Item {} is saved", item.getId());
    }

    public List<ItemResponse> getAllItems() {
        List<Item> items = itemRepository.findAll();
        return items.stream().map(this::mapToItemResponse).toList();
    }

    private ItemResponse mapToItemResponse(Item item) {
        return new ItemResponse(item.getId(), item.getName(), item.getDescription(), item.getSkuCode(), item.getPrice());
    }
}

