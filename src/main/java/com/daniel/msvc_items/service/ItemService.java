package com.daniel.msvc_items.service;

import java.util.List;
import java.util.Optional;

import com.daniel.msvc_items.model.Item;

public interface ItemService {


    List<Item> findAll();

    Optional<Item> findById(Long id);
}
