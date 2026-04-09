package com.hospital.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.entity.InventoryItem;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {
    List<InventoryItem> findByCurrentStockLessThan(int threshold);
}