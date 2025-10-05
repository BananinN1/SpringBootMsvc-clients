package com.daniel.msvc_items.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.daniel.msvc_items.client.UsersFeingClient;
import com.daniel.msvc_items.model.Item;
import com.daniel.msvc_items.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private UsersFeingClient usersFeingClient;

   @Override
    public List<Item> findAll() {
        return usersFeingClient.list().getBody().stream().map(users -> {
            return new Item(users, new Random().nextInt(10));
        }).collect(Collectors.toList());
    }

    @Override
    public Optional<Item> findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }
    
}
