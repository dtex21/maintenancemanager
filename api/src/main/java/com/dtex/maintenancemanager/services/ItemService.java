package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.ItemMapper;
import com.dtex.maintenancemanager.dtos.requests.ItemRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.ItemResponseDTO;
import com.dtex.maintenancemanager.models.Item;
import com.dtex.maintenancemanager.repositories.ItemRepository;

@Service
public class ItemService extends AbstractBaseService<Item, ItemRepository, ItemRequestDTO, ItemResponseDTO, ItemMapper> {
}
