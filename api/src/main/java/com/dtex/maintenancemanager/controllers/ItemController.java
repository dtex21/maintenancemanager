package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.ItemMapper;
import com.dtex.maintenancemanager.dtos.requests.ItemRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.ItemResponseDTO;
import com.dtex.maintenancemanager.models.Item;
import com.dtex.maintenancemanager.repositories.ItemRepository;
import com.dtex.maintenancemanager.services.ItemService;

@RestController
@RequestMapping("/items")
public class ItemController extends AbstractBaseController<Item, ItemRepository, ItemRequestDTO, ItemResponseDTO, ItemMapper, ItemService> {
}
