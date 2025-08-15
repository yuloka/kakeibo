package com.example.kakeibo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface KakeiboRepository extends JpaRepository<Kakeibo, Long> {
    List<Kakeibo> findByCategoryContaining(String category);
    List<Kakeibo> findByMemoContaining(String memo);
}

