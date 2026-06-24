package com.example.demo.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name="Inventroy-Service")
public interface InventoryClient {
	@PostMapping("/api/inventory/{Order-Id}/commit")
	void commitInventory(@PathVariable String OrdeId);
	
	@PostMapping("/api/inventory/{Order-Id}/rollback")
	void rollbackInventory(@PathVariable String OrdeId);

}
