package com.example.b3.controller;

import com.example.b3.model.dto.request.CreateItemRequest;
import com.example.b3.model.dto.request.UpdateItemRequest;
import com.example.b3.model.dto.response.ApiDataResponse;
import com.example.b3.model.dto.response.ItemResponse;
import com.example.b3.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/items")
@RequiredArgsConstructor

public class ItemController {

    private final ItemService itemService;

    // CREATE ITEM
    @PostMapping

    public ResponseEntity<ApiDataResponse<ItemResponse>>
    createItem(@RequestBody CreateItemRequest request) {

        ItemResponse response =
                itemService.createItem(request);

        return new ResponseEntity<>(

                ApiDataResponse.<ItemResponse>builder()
                        .success(true)
                        .message("Create item success")
                        .data(response)
                        .httpStatus(HttpStatus.CREATED)
                        .build(),

                HttpStatus.CREATED
        );
    }

    // GET ITEM BY ID
    @GetMapping("/{id}")

    public ResponseEntity<ApiDataResponse<ItemResponse>>
    getItemById(@PathVariable Long id) {

        try {

            ItemResponse response =
                    itemService.getItemById(id);

            return ResponseEntity.ok(

                    ApiDataResponse.<ItemResponse>builder()
                            .success(true)
                            .message("Get item success")
                            .data(response)
                            .httpStatus(HttpStatus.OK)
                            .build()
            );

        } catch (RuntimeException e) {

            return new ResponseEntity<>(

                    ApiDataResponse.<ItemResponse>builder()
                            .success(false)
                            .message(e.getMessage())
                            .data(null)
                            .httpStatus(HttpStatus.NOT_FOUND)
                            .build(),

                    HttpStatus.NOT_FOUND
            );
        }
    }

    // UPDATE ITEM
    @PutMapping("/{id}")

    public ResponseEntity<ApiDataResponse<ItemResponse>>
    updateItem(@PathVariable Long id,
               @RequestBody UpdateItemRequest request) {

        try {

            ItemResponse response =
                    itemService.updateItem(id, request);

            return ResponseEntity.ok(

                    ApiDataResponse.<ItemResponse>builder()
                            .success(true)
                            .message("Update item success")
                            .data(response)
                            .httpStatus(HttpStatus.OK)
                            .build()
            );

        } catch (RuntimeException e) {

            return new ResponseEntity<>(

                    ApiDataResponse.<ItemResponse>builder()
                            .success(false)
                            .message(e.getMessage())
                            .data(null)
                            .httpStatus(HttpStatus.NOT_FOUND)
                            .build(),

                    HttpStatus.NOT_FOUND
            );
        }
    }

    // DELETE ITEM
    @DeleteMapping("/{id}")

    public ResponseEntity<Void> deleteItem(
            @PathVariable Long id) {

        try {

            itemService.deleteItem(id);

            // 204 No Content
            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {

            // 404 Not Found
            return ResponseEntity.notFound().build();
        }
    }
}