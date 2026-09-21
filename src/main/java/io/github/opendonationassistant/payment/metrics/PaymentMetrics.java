package io.github.opendonationassistant.payment.metrics;

import io.micrometer.core.instrument.MeterRegistry;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

@Singleton
public class PaymentMetrics {

  public static final String CREATED_METRIC_NAME = "payment.created";
  public static final String NOTIFICATION_RECEIVED_METRIC_NAME =
    "payment.notification.received";
  public static final String COMPLETED_METRIC_NAME = "payment.completed";
  public static final String FAILED_METRIC_NAME = "payment.failed";
  public static final String GATEWAY_TAG = "gateway";
  public static final String UNKNOWN_GATEWAY = "unknown";

  private final MeterRegistry registry;

  @Inject
  public PaymentMetrics(MeterRegistry registry) {
    this.registry = registry;
  }

  public void paymentCreated(@Nullable String gateway) {
    counter(CREATED_METRIC_NAME, gateway).increment();
  }

  public void paymentNotificationReceived(@Nullable String gateway) {
    counter(NOTIFICATION_RECEIVED_METRIC_NAME, gateway).increment();
  }

  public void paymentCompleted(@Nullable String gateway) {
    counter(COMPLETED_METRIC_NAME, gateway).increment();
  }

  public void paymentFailed(@Nullable String gateway) {
    counter(FAILED_METRIC_NAME, gateway).increment();
  }

  private io.micrometer.core.instrument.Counter counter(
    String name,
    @Nullable String gateway
  ) {
    return registry.counter(
      name,
      GATEWAY_TAG,
      Optional.ofNullable(gateway).orElse(UNKNOWN_GATEWAY)
    );
  }
}
