package io.github.opendonationassistant.payment.commands;

import io.github.opendonationassistant.commons.logging.ODALogger;
import io.github.opendonationassistant.gateway.AbstractGatewayRepository;
import io.github.opendonationassistant.payment.metrics.PaymentMetrics;
import io.github.opendonationassistant.payment.repository.PaymentRepository;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Consumes;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;
import io.micronaut.scheduling.TaskExecutors;
import io.micronaut.scheduling.annotation.ExecuteOn;
import io.micronaut.security.annotation.Secured;
import io.micronaut.security.rules.SecurityRule;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import java.util.Map;

@Controller
public class CryptoCloudNotification {

  private final ODALogger log = new ODALogger(this);

  private final PaymentRepository payments;
  private final AbstractGatewayRepository gateways;
  private final PaymentMetrics metrics;

  @Inject
  public CryptoCloudNotification(
    PaymentRepository payments,
    AbstractGatewayRepository gateways,
    PaymentMetrics metrics
  ) {
    this.payments = payments;
    this.gateways = gateways;
    this.metrics = metrics;
  }

  @Get("/notification/cryptocloud")
  @Secured(SecurityRule.IS_ANONYMOUS)
  @Operation(hidden = true)
  public void emptyResponse() {}

  @Post("/notification/cryptocloud")
  @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
  @Secured(SecurityRule.IS_ANONYMOUS)
  @ExecuteOn(TaskExecutors.BLOCKING)
  @Operation(hidden = true)
  public void handleCryptocloudEvent(String invoice_id, String status) {
    log.info(
      "CryptoCloud Payment Event",
      Map.of("invoice_id", invoice_id, "status", status)
    );

    if (!"success".equals(status)) {
      return;
    }

    metrics.paymentNotificationReceived("cryptocloud");
    payments
      .getByGatewayId("INV-%s".formatted(invoice_id))
      .ifPresent(payment -> payment.complete(gateways).join());
  }
}
