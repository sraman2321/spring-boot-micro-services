package com.rs.users.controller;

import com.rs.users.dto.APIResponse;
import com.rs.users.entity.Item;
import com.rs.users.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/items")
@RestController
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class ItemController {

    private final ItemRepository itemRepository;

    @GetMapping
    public ResponseEntity<APIResponse<Page<Item>>> items(int offset, int limit) {
        return
                ResponseEntity
                        .ok(APIResponse.success(itemRepository.findAll(PageRequest.of(offset, limit))));
    }
}
