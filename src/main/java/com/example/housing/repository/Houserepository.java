package com.example.housing.repository;

import com.example.housing.model.HouseInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;

@Repository
public interface Houserepository extends JpaRepository<HouseInfo,Integer> {

    @Query(value = "select avg(sale_price) from house_info", nativeQuery = true)
    public double avgsale();

    // output:- 4000000.0000

    @Query(value = "select max(sale_price) from house_info", nativeQuery = true)
    public int maxPrice();

    // output:-5000000

    @Query(value ="select avg(sale_price)from house_info where loaction =? 1",nativeQuery = true)
    public double avgSalePrice(String location);
}



