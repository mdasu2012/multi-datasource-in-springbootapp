package com.example.inventory_service.InventoryService.controller;

import com.example.inventory_service.InventoryService.entity.Inventory;
import com.example.inventory_service.InventoryService.service.InventoryService;
import org.springframework.web.bind.annotation.*;

//@RestController
//@RequestMapping(value = "/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }


   // @GetMapping(value = "/get/{productId}")
    public  String getInventory(@PathVariable String productId){
        System.out.println("*********** getInventory checking inventory for product id  "+ productId);
        return  productId.equals("1")? "IN STOCK": "OUT-OF-STOCK";
    }

  //  @GetMapping(value = "/{productId}")
    public  Inventory checkInventory(@PathVariable Long productId){
        System.out.println("***********checking inventory for product id  "+ productId);
        return  inventoryService.checkStock(productId);
    }


    //@PostMapping(value = "/")
    public  String addProduct(@RequestBody Inventory inventory){
        System.out.println("***********checking inventory for product id  "+ inventory);
        return  inventoryService.addProduct(inventory);
    }

}
