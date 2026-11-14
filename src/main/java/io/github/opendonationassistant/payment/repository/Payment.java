package io.github.opendonationassistant.payment.repository;

import io.github.opendonationassistant.events.payments.PaymentFacade;
import io.github.opendonationassistant.gateway.AbstractGatewayRepository;
import io.github.opendonationassistant.payment.metrics.PaymentMetrics;
import io.github.opendonationassistant.wordblacklist.WordFilterRepository;
import io.micronaut.serde.annotation.Serdeable;
import java.util.concurrent.CompletableFuture;

@Serdeable
public class Payment {

  private PaymentData data;
  protected PaymentDataRepository dataRepository;
  protected PaymentFacade facade;
  protected WordFilterRepository wordFilterRepository;
  protected PaymentMetrics metrics;

  public Payment(
    PaymentData data,
    PaymentDataRepository dataRepository,
    PaymentFacade facade,
    WordFilterRepository wordFilterRepository,
    PaymentMetrics metrics
  ) {
    this.data = data;
    this.dataRepository = dataRepository;
    this.facade = facade;
    this.wordFilterRepository = wordFilterRepository;
    this.metrics = metrics;
  }

  public void save() {
    if (dataRepository.getById(data.id()).isEmpty()) {
      dataRepository.save(data);
    } else {
      dataRepository.update(data);
    }
  }

  public CompletableFuture<Payment> complete(AbstractGatewayRepository gateways) {
    return CompletableFuture.completedFuture(this);
  }

  public PaymentData getData() {
    return this.data;
  }

  public PaymentStatus status() {
    return PaymentStatus.from(this.data.status());
  }

  public PaymentState state() {
    return PaymentState.from(this.data);
  }
}
