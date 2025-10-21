package com.dileep.payment.web;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class PaymentController {
  private static final Logger log = LoggerFactory.getLogger(PaymentController.class);

  @PostMapping("/payment/authorize/{orderId}")
  public ResponseEntity<?> authorize(@PathVariable String orderId, @RequestHeader(value="Idempotency-Key", required=false) String key) throws InterruptedException {
    // Simulate variable latency and occasional failure
    long delay = ThreadLocalRandom.current().nextLong(50, 150);
    Thread.sleep(delay);
    if (ThreadLocalRandom.current().nextInt(100) < 5) { // 5% failure
      log.warn("PSP simulated failure for {}", orderId);
      return ResponseEntity.status(502).body("psp-failure");
    }
    log.info("Authorized payment for {}", orderId);
    return ResponseEntity.ok().build();
  }
}
