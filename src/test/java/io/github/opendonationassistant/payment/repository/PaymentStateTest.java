package io.github.opendonationassistant.payment.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.opendonationassistant.commons.Amount;
import java.util.List;
import org.junit.jupiter.api.Test;

public class PaymentStateTest {

  @Test
  public void initedStatusMapsToNonTerminalInitedState() {
    final PaymentState state = PaymentState.from(data("inited"));

    assertInstanceOf(PaymentState.Inited.class, state);
    assertEquals(PaymentStatus.INITED, state.status());
    assertFalse(state.isTerminal());
  }

  @Test
  public void completedStatusMapsToTerminalCompletedState() {
    final PaymentState state = PaymentState.from(data("completed"));

    assertInstanceOf(PaymentState.Completed.class, state);
    assertEquals(PaymentStatus.COMPLETED, state.status());
    assertTrue(state.isTerminal());
  }

  @Test
  public void failedStatusMapsToTerminalFailedState() {
    final PaymentState state = PaymentState.from(data("failed"));

    assertInstanceOf(PaymentState.Failed.class, state);
    assertEquals(PaymentStatus.FAILED, state.status());
    assertTrue(state.isTerminal());
  }

  @Test
  public void stateExposesUnderlyingData() {
    final PaymentData data = data("inited");

    assertEquals(data, PaymentState.from(data).data());
  }

  private PaymentData data(String status) {
    return new PaymentData(
      "id",
      "yookassa",
      "gateway-id",
      "card",
      "nickname",
      "message",
      "recipient",
      new Amount(100, 0, "RUB"),
      null,
      "credential-id",
      null,
      null,
      null,
      status,
      List.of(),
      List.of(),
      null
    );
  }
}
