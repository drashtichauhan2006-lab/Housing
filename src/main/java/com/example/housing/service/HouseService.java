package com.example.housing.service;

import com.example.housing.model.HouseInfo;
import com.example.housing.repository.Houserepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HouseService{
    @Autowired
    Houserepository houserepository;

    public void saveAllHouse(List<HouseInfo> list){
           houserepository.saveAll(list);
    }

    public double getAvgSalePrice(){
       return houserepository.avgsale();
    }

    public int maxvalue(){
        return houserepository.maxPrice();
    }

    public double avgPrice(String location){
        return houserepository.avgSalePrice(location);
    }
}

