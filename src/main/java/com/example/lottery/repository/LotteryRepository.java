package com.example.lottery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.lottery.model.LotteryResult;

public interface LotteryRepository extends JpaRepository<LotteryResult, Long> {
}
