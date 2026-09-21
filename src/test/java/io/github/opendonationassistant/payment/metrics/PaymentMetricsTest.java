package io.github.opendonationassistant.payment.metrics;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.Test;

public class PaymentMetricsTest {

  @Test
  public void countsCreatedPaymentsPerGateway() {
    var registry = new SimpleMeterRegistry();
    var metrics = new PaymentMetrics(registry);

    metrics.paymentCreated("yookassa");
    metrics.paymentCreated("yookassa");
    metrics.paymentCreated("fake");
    metrics.paymentCreated(null);

    assertEquals(
      2,
      registry
        .counter(
          PaymentMetrics.CREATED_METRIC_NAME,
          PaymentMetrics.GATEWAY_TAG,
          "yookassa"
        )
        .count()
    );
    assertEquals(
      1,
      registry
        .counter(PaymentMetrics.CREATED_METRIC_NAME, PaymentMetrics.GATEWAY_TAG, "fake")
        .count()
    );
    assertEquals(
      1,
      registry
        .counter(
          PaymentMetrics.CREATED_METRIC_NAME,
          PaymentMetrics.GATEWAY_TAG,
          PaymentMetrics.UNKNOWN_GATEWAY
        )
        .count()
    );
  }

  @Test
  public void countsReceivedNotificationsPerGateway() {
    var registry = new SimpleMeterRegistry();
    var metrics = new PaymentMetrics(registry);

    metrics.paymentNotificationReceived("yookassa");
    metrics.paymentNotificationReceived("yookassa");
    metrics.paymentNotificationReceived("cryptocloud");

    assertEquals(
      2,
      registry
        .counter(
          PaymentMetrics.NOTIFICATION_RECEIVED_METRIC_NAME,
          PaymentMetrics.GATEWAY_TAG,
          "yookassa"
        )
        .count()
    );
    assertEquals(
      1,
      registry
        .counter(
          PaymentMetrics.NOTIFICATION_RECEIVED_METRIC_NAME,
          PaymentMetrics.GATEWAY_TAG,
          "cryptocloud"
        )
        .count()
    );
  }

  @Test
  public void countsCompletedPaymentsPerGateway() {
    var registry = new SimpleMeterRegistry();
    var metrics = new PaymentMetrics(registry);

    metrics.paymentCompleted("robokassa");
    metrics.paymentCompleted("robokassa");
    metrics.paymentCompleted("yookassa");

    assertEquals(
      2,
      registry
        .counter(
          PaymentMetrics.COMPLETED_METRIC_NAME,
          PaymentMetrics.GATEWAY_TAG,
          "robokassa"
        )
        .count()
    );
    assertEquals(
      1,
      registry
        .counter(
          PaymentMetrics.COMPLETED_METRIC_NAME,
          PaymentMetrics.GATEWAY_TAG,
          "yookassa"
        )
        .count()
    );
  }

  @Test
  public void countsFailedPaymentsPerGateway() {
    var registry = new SimpleMeterRegistry();
    var metrics = new PaymentMetrics(registry);

    metrics.paymentFailed("yoomoney");
    metrics.paymentFailed("yoomoney");

    assertEquals(
      2,
      registry
        .counter(
          PaymentMetrics.FAILED_METRIC_NAME,
          PaymentMetrics.GATEWAY_TAG,
          "yoomoney"
        )
        .count()
    );
  }
}
