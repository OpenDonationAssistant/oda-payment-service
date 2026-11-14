package io.github.opendonationassistant.payment.repository;

public enum PaymentStatus {
  INITED("inited"),
  COMPLETED("completed"),
  FAILED("failed");

  private final String value;

  PaymentStatus(String value) {
    this.value = value;
  }

  public String value() {
    return this.value;
  }

  public static PaymentStatus from(String value) {
    for (final PaymentStatus status : values()) {
      if (status.value.equals(value)) {
        return status;
      }
    }
    throw new IllegalArgumentException("Unknown payment status: " + value);
  }
}
