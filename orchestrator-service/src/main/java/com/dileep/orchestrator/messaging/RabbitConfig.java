package com.dileep.orchestrator.messaging;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
  public static final String QUEUE = "orders.created.q";
  @Bean
  public Queue ordersQueue() { return new Queue(QUEUE, true); }
}
