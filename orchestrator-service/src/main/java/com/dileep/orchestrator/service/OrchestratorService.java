package com.dileep.orchestrator.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class OrchestratorService {
  private static final Logger log = LoggerFactory.getLogger(OrchestratorService.class);
  private final WebClient.Builder web;

  public void process(String orderId, String customerId) {
    // Step 1: reserve inventory
    web.baseUrl("http://localhost:8083").build().post().uri("/inventory/reserve/" + orderId)
      .retrieve().toBodilessEntity().block();

    // Step 2: authorize payment
    web.baseUrl("http://localhost:8082").build().post().uri("/payment/authorize/" + orderId)
      .retrieve().toBodilessEntity().block();

    log.info("Order {} orchestrated for customer {}", orderId, customerId);
  }
}
