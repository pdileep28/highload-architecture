package com.dileep.inventory.web;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class InventoryController {
  private static final Logger log = LoggerFactory.getLogger(InventoryController.class);

  @PostMapping("/inventory/reserve/{orderId}")
  public ResponseEntity<?> reserve(@PathVariable String orderId) throws InterruptedException {
    long delay = ThreadLocalRandom.current().nextLong(10, 60);
    Thread.sleep(delay);
    log.info("Reserved inventory for {}", orderId);
    return ResponseEntity.ok().build();
  }
}
