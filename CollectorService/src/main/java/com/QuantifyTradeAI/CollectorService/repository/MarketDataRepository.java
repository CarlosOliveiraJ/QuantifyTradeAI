package com.QuantifyTradeAI.CollectorService.repository;

import com.QuantifyTradeAI.CollectorService.domain.MarketData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarketDataRepository extends JpaRepository<MarketData, Long> {
}
