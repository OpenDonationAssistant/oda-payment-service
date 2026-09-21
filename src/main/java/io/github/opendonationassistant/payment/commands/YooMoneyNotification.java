package io.github.opendonationassistant.payment.commands;

import io.github.opendonationassistant.commons.ToString;
import io.github.opendonationassistant.gateway.AbstractGatewayRepository;
import io.github.opendonationassistant.payment.metrics.PaymentMetrics;
import io.github.opendonationassistant.payment.repository.PaymentRepository;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Post;
import io.micronaut.scheduling.TaskExecutors;
import io.micronaut.scheduling.annotation.ExecuteOn;
import io.micronaut.security.annotation.Secured;
import io.micronaut.security.rules.SecurityRule;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import java.util.Map;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

@Controller
public class YooMoneyNotification {

  private Logger log = LoggerFactory.getLogger(YooMoneyNotification.class);
  private AbstractGatewayRepository gateways;
  private PaymentRepository payments;
  private PaymentMetrics metrics;

  @Inject
  public YooMoneyNotification(
    AbstractGatewayRepository gateways,
    PaymentRepository payments,
    PaymentMetrics metrics
  ) {
    this.gateways = gateways;
    this.payments = payments;
    this.metrics = metrics;
  }

  @Post(
    value = "/notification/yoomoney",
    consumes = MediaType.APPLICATION_FORM_URLENCODED
  )
  @Secured(SecurityRule.IS_ANONYMOUS)
  @ExecuteOn(TaskExecutors.BLOCKING)
  @Operation(hidden = true)
  public void handleYooMoneyEvent(@Body Map<String, Object> event) {
    MDC.put("context", ToString.asJson(Map.of("event", event)));
    log.info("YooMoney Payment Event");

    metrics.paymentNotificationReceived("yoomoney");
    Optional.ofNullable(event.get("label"))
      .flatMap(paymentId -> {
        return payments.getById((String) paymentId);
      })
      .ifPresent(payment -> payment.complete(gateways).join());
  }
}
