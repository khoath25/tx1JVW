package com.coffeeclub.demo.repository;

import com.coffeeclub.demo.entity.MonAn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonAnRepository extends JpaRepository<MonAn, String> {
    // JpaRepository đã cung cấp sẵn hàm save() để lưu dữ liệu
}