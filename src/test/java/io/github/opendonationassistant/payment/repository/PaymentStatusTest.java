package io.github.opendonationassistant.payment.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class PaymentStatusTest {

  @Test
  public void parsesInitedStatus() {
    assertEquals(PaymentStatus.INITED, PaymentStatus.from("inited"));
  }

  @Test
  public void parsesCompletedStatus() {
    assertEquals(PaymentStatus.COMPLETED, PaymentStatus.from("completed"));
  }

  @Test
  public void parsesFailedStatus() {
    assertEquals(PaymentStatus.FAILED, PaymentStatus.from("failed"));
  }

  @Test
  public void rejectsUnknownStatus() {
    assertThrows(
      IllegalArgumentException.class,
      () -> PaymentStatus.from("unknown")
    );
  }

  @Test
  public void exposesPersistedValue() {
    assertEquals("inited", PaymentStatus.INITED.value());
    assertEquals("completed", PaymentStatus.COMPLETED.value());
    assertEquals("failed", PaymentStatus.FAILED.value());
  }
}
