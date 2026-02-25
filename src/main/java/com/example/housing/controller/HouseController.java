package com.example.housing.controller;

import com.example.housing.model.HouseInfo;
import com.example.housing.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("house")
public class HouseController{
    @Autowired
    HouseService houseService;

    @PostMapping("save-all")
    public void saveAll(@RequestBody List<HouseInfo> list){
        houseService.saveAllHouse(list);
    }

    @GetMapping("avg-price")
    public double avgPrice(){
        return houseService.getAvgSalePrice();
    }

    @GetMapping("max-value")
    public int maxprice(){
        return houseService.maxvalue();
    }

    @GetMapping("/avg-price/{location}")
    public double avgpricee(@PathVariable String location) {
        return houseService.avgPrice(location);
    }
}
