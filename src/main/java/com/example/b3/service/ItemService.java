package com.example.b3.service;

import com.example.b3.model.dto.request.CreateItemRequest;
import com.example.b3.model.dto.request.UpdateItemRequest;
import com.example.b3.model.dto.response.ItemResponse;
import com.example.b3.model.entity.Item;
import com.example.b3.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class ItemService {
   private final ItemRepository itemRepository;
   //create
    public ItemResponse createItem(CreateItemRequest request) {
        //tao obj item
        Item item =Item.builder().name(request.getName()).price(request.getPrice())
                .quantity(request.getQuantity()).build();
        itemRepository.save(item);
        return ItemResponse.builder().id(item.getId())
                .name(item.getName())
                .price(item.getPrice())
                .quantity(item.getQuantity())
                .build();
    }

    //get item by id
    public ItemResponse getItemById(Long id) {
        //tim item theoid
        Item item = itemRepository.findById(id).orElseThrow(()->
                new RuntimeException("item not found"));
        return ItemResponse.builder()
                .id(item.getId())
                .name(item.getName())
                .price(item.getPrice())
                .quantity(item.getQuantity())
                .build();
    }

    //update item
    public ItemResponse updateItem(Long id, UpdateItemRequest request) {
        //kiem tra item xem ton tai ko
        Item item = itemRepository.findById(id).orElseThrow(()->
                new RuntimeException("item not found"));

        //cap nhat du lieu
        item.setName(request.getName());
        item.setPrice(request.getPrice());
        item.setQuantity(request.getQuantity());
        itemRepository.save(item);

        return ItemResponse.builder()
                  .id(item.getId())
                .name(item.getName())
                .price(item.getPrice())
                .quantity(item.getQuantity())
                .build();
    }

    //delete item
    public void deleteItem(Long id) {
        Item item =itemRepository.findById(id).orElseThrow(()->
                new RuntimeException("item not found"));
        itemRepository.delete(item);
    }
}
