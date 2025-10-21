package com.dileep.orchestrator.messaging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.dileep.orchestrator.service.OrchestratorService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderCreatedListener {
  private static final Logger log = LoggerFactory.getLogger(OrderCreatedListener.class);
  private final ObjectMapper mapper = new ObjectMapper();
  private final OrchestratorService orchestrator;

  @RabbitListener(queues = RabbitConfig.QUEUE)
  public void onMessage(String payload) throws Exception {
    JsonNode n = mapper.readTree(payload);
    String orderId = n.get("orderId").asText();
    String customerId = n.get("customerId").asText();
    log.info("Consumed ORDER_CREATED for {}", orderId);
    orchestrator.process(orderId, customerId);
  }
}
